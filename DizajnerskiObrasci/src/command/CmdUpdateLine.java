package command;

import geometry.Line;

public class CmdUpdateLine implements Command {
	private Line originalVersion;
	private Line oldVersion;
	private Line newVersion;
	private String log;

	public CmdUpdateLine(Line oldVersion, Line newVersion) {
		this.oldVersion = oldVersion;
		this.newVersion = newVersion;
		this.originalVersion = (Line) oldVersion.clone();
	}

	@Override
	public void execute() {
		oldVersion.getStartPoint().setX(newVersion.getStartPoint().getX());
		oldVersion.getStartPoint().setY(newVersion.getStartPoint().getY());
		oldVersion.getEndPoint().setX(newVersion.getEndPoint().getX());
		oldVersion.getEndPoint().setY(newVersion.getEndPoint().getY());
		oldVersion.setOutColor(newVersion.getOutColor());
		oldVersion.setSelected(newVersion.isSelected());

		log = "update_execute:" + originalVersion + "/" + newVersion;
	}

	@Override
	public void unexecute() {
		oldVersion.getStartPoint().setX(originalVersion.getStartPoint().getX());
		oldVersion.getStartPoint().setY(originalVersion.getStartPoint().getY());
		oldVersion.getEndPoint().setX(originalVersion.getEndPoint().getX());
		oldVersion.getEndPoint().setY(originalVersion.getEndPoint().getY());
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
