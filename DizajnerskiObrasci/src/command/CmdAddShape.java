package command;

import geometry.Shape;
import model.DrawingModel;

public class CmdAddShape implements Command {
	private String log;
	private Shape shape;
	private DrawingModel model;

	public CmdAddShape(Shape shape, DrawingModel model) {
		this.shape = shape;
		this.model = model;
	}

	@Override
	public void execute() {
		this.model.addShape(shape);
		log = "addShape_execute:" + shape;
	}

	@Override
	public void unexecute() {
		this.model.removeShape(shape);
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
