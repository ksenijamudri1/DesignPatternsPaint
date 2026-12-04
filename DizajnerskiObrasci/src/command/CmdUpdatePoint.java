package command;

import geometry.Point;

public class CmdUpdatePoint implements Command {
	private Point originalVersion;
	private Point oldVersion;
	private Point newVersion;
	private String log;

	public CmdUpdatePoint(Point oldVersion, Point newVersion) {
		this.oldVersion = oldVersion;
		this.newVersion = newVersion;
		this.originalVersion = (Point) oldVersion.clone();
	}

	@Override
	public void execute() {
		oldVersion.setX(newVersion.getX());
		oldVersion.setY(newVersion.getY());
		oldVersion.setOutColor(newVersion.getOutColor());
		oldVersion.setSelected(newVersion.isSelected());

		log = "update_execute:" + originalVersion + "/" + newVersion;
	}

	@Override
	public void unexecute() {
		oldVersion.setX(originalVersion.getX());
		oldVersion.setY(originalVersion.getY());
		oldVersion.setOutColor(originalVersion.getOutColor());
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
