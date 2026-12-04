package command;

import geometry.Shape;
import model.DrawingModel;

public class CmdToFront implements Command {
	private Shape shape;
	private DrawingModel model;
	private int index;
	private String log;

	public CmdToFront(Shape shape, DrawingModel model) {
		this.shape = shape;
		this.model = model;
	}

	@Override
	public void execute() {
		index = model.getIndex(shape);
		if (index != 0) {
			model.removeShape(shape);
			model.addShapeAtIndex(shape, index - 1);
		}
		log = "tofront_execute:" + shape;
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
