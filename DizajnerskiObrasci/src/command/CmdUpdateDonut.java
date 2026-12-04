package command;

import geometry.Donut;

public class CmdUpdateDonut implements Command {
	private Donut originalVersion;
	private Donut oldVersion;
	private Donut newVersion;
	private String log;

	public CmdUpdateDonut(Donut oldVersion, Donut newVersion) {
		this.oldVersion = oldVersion;
		this.newVersion = newVersion;
		this.originalVersion = (Donut) oldVersion.clone();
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
		oldVersion.setInnerRadius(newVersion.getInnerRadius());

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
		oldVersion.setInnerRadius(originalVersion.getInnerRadius());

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
