package command;

import adapter.HexagonAdapter;

public class CmdUpdateHexagon implements Command {
	private HexagonAdapter originalVersion;
	private HexagonAdapter oldVersion;
	private HexagonAdapter newVersion;
	private String log;

	public CmdUpdateHexagon(HexagonAdapter oldVersion, HexagonAdapter newVersion) {
		this.oldVersion = oldVersion;
		this.newVersion = newVersion;
		this.originalVersion = (HexagonAdapter) oldVersion.clone();
	}

	@Override
	public void execute() {
		oldVersion.getHexagon().setX(newVersion.getHexagon().getX());
		oldVersion.getHexagon().setY(newVersion.getHexagon().getY());
		oldVersion.getHexagon().setR(newVersion.getHexagon().getR());
		oldVersion.setOuterColor(newVersion.getOuterColor());
		oldVersion.setInnerColor(newVersion.getInnerColor());
		oldVersion.setSelected(newVersion.isSelected());

		log = "update_execute:" + originalVersion + "/" + newVersion;
	}

	@Override
	public void unexecute() {
		oldVersion.getHexagon().setX(originalVersion.getHexagon().getX());
		oldVersion.getHexagon().setY(originalVersion.getHexagon().getY());
		oldVersion.getHexagon().setR(originalVersion.getHexagon().getR());
		oldVersion.setOuterColor(originalVersion.getOuterColor());
		oldVersion.setInnerColor(originalVersion.getInnerColor());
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
