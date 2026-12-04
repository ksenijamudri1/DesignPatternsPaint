package command;

import geometry.Shape;
import model.DrawingModel;

public class CmdBringToBack implements Command {

	private Shape shape;
	private DrawingModel model;
	private int beforeIndex;
	private String log;

	public CmdBringToBack(Shape shape, DrawingModel model) {
		this.shape = shape;
		this.model = model;
	}

	@Override
	public void execute() {
		beforeIndex = model.getListOfShapes().indexOf(shape);

		model.removeShape(shape);
		model.getListOfShapes().add(model.getListOfShapes().size(), shape);
		log = "bringtoback_execute:" + shape;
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
