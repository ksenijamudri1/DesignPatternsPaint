package command;

import geometry.Shape;
import model.DrawingModel;

public class CmdToBack implements Command {
	private DrawingModel model;
	private String log;
	private Shape shape;
	private int index;

	public CmdToBack(Shape shape, DrawingModel model) {
		this.shape = shape;
		this.model = model;
	}

	@Override
	public void execute() {
		index = model.getIndex(shape);
		if (index == (model.getListOfShapes().size() - 1))
			return;

		model.removeShape(shape);
		model.addShapeAtIndex(shape, index + 1);

		log = "toback_execute:" + shape;
	}

	@Override
	public void unexecute() {
		model.removeShape(shape);
		model.addShapeAtIndex(shape, index);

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
