package command;

import geometry.Circle;

public class CmdUpdateCircle implements Command {

	private Circle originalVersion;
	private Circle oldVersion;
	private Circle newVersion;
	private String log;

	public CmdUpdateCircle(Circle oldVersion, Circle newVersion) {
		this.oldVersion = oldVersion;
		this.newVersion = newVersion;
		this.originalVersion = (Circle) oldVersion.clone();
	}

	@Override
	public void execute() {
		oldVersion.getCenter().setX(newVersion.getCenter().getX());
		oldVersion.getCenter().setY(newVersion.getCenter().getY());
		try {
			oldVersion.setRadius(newVersion.getRadius());
		} catch (Exception e) {
			e.printStackTrace();
		}
		oldVersion.setOutColor(newVersion.getOutColor());
		oldVersion.setInColor(newVersion.getInColor());
		oldVersion.setSelected(newVersion.isSelected());

		log = "update_execute:" + originalVersion + "/" + newVersion;
	}

	@Override
	public void unexecute() {
		oldVersion.getCenter().setX(originalVersion.getCenter().getX());
		oldVersion.getCenter().setY(originalVersion.getCenter().getY());
		try {
			oldVersion.setRadius(originalVersion.getRadius());
		} catch (Exception e) {
			e.printStackTrace();
		}
		oldVersion.setOutColor(originalVersion.getOutColor());
		oldVersion.setInColor(originalVersion.getInColor());
		oldVersion.setSelected(originalVersion.isSelected());

		log = "undo";
	}

	@Override
	public String getLog() {
		return log;
	}

	@Override
	public void setLog(String log) {
		this.log = log;
	}
}
