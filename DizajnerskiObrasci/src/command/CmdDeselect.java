package command;

import geometry.Shape;

public class CmdDeselect implements Command {

	private Shape shape;
	private String log;
	
	public CmdDeselect(Shape shape) {
		this.shape = shape;
	}
	
	@Override
	public void execute() {
		shape.setSelected(false);
		log = "deselected:" + shape.toString();
	}

	@Override
	public void unexecute() {
		shape.setSelected(true);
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
