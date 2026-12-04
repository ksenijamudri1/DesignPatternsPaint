package command;

import geometry.Shape;

public class CmdSelect implements Command {

	private Shape shape;
	private String log;
	
	public CmdSelect(Shape shape) {
		this.shape = shape;
	}
	
	@Override
	public void execute() {
		shape.setSelected(true);
		log = "selected:" + shape.toString();
	}

	@Override
	public void unexecute() {
		shape.setSelected(false);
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
