package command;

import geometry.Rectangle;

public class CmdUpdateRectangle implements Command {
	private Rectangle originalVersion;
	private Rectangle oldVersion;
	private Rectangle newVersion;
	private String log;

	public CmdUpdateRectangle(Rectangle oldVersion, Rectangle newVersion) {
		this.oldVersion = oldVersion;
		this.newVersion = newVersion;
		this.originalVersion = (Rectangle) oldVersion.clone();
	}

	@Override
	public void execute() {
		oldVersion.getUpperLeftPoint().setX(newVersion.getUpperLeftPoint().getX());
		oldVersion.getUpperLeftPoint().setY(newVersion.getUpperLeftPoint().getY());
		oldVersion.setOutColor(newVersion.getOutColor());
		oldVersion.setInColor(newVersion.getInColor());
		oldVersion.setSelected(newVersion.isSelected());
		oldVersion.setHeight(newVersion.getHeight());
		oldVersion.setWidth(newVersion.getWidth());

		log = "update_execute:" + originalVersion + "/" + newVersion;
	}

	@Override
	public void unexecute() {
		oldVersion.getUpperLeftPoint().setX(originalVersion.getUpperLeftPoint().getX());
		oldVersion.getUpperLeftPoint().setY(originalVersion.getUpperLeftPoint().getY());
		oldVersion.setOutColor(originalVersion.getOutColor());
		oldVersion.setInColor(originalVersion.getInColor());
		oldVersion.setSelected(originalVersion.isSelected());
		oldVersion.setHeight(originalVersion.getHeight());
		oldVersion.setWidth(originalVersion.getWidth());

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
