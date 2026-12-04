package command;

import geometry.Shape;
import model.DrawingModel;

public class CmdDeleteShapes implements Command {

	private String log;
	private DrawingModel model;
	private Shape toDelete;
	private int before;

	public CmdDeleteShapes(Shape shape, DrawingModel model) {
		this.model = model;
		toDelete = shape;
	}

	@Override
	public void execute() {
		before = model.getListOfShapes().indexOf(toDelete);
		model.getListOfShapes().remove(toDelete);

		log = "delete_execute:" + toDelete.toString();
	}

	@Override
	public void unexecute() {
		model.getListOfShapes().add(before, toDelete);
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
