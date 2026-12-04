package command;

import geometry.Shape;
import model.DrawingModel;

public class CmdBringToFront implements Command {
	private Shape shape;
	private DrawingModel model;
	private String log;
	private int beforeIndex;

	public CmdBringToFront(Shape shape, DrawingModel model) {
		this.model = model;
		this.shape = shape;
	}

	@Override
	public void execute() {
		beforeIndex = model.getIndex(shape);
		model.removeShape(shape);
		model.getListOfShapes().add(0, shape);

		log = "bringtofront_execute:" + shape;
	}

	@Override
	public void unexecute() {
		if (beforeIndex > model.getListOfShapes().size() - 1)
			return;
		model.removeShape(shape);
		model.addShapeAtIndex(shape, beforeIndex);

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
