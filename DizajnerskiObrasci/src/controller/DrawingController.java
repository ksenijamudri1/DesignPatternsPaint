package controller;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Stack;

import javax.swing.DefaultListModel;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import adapter.HexagonAdapter;
import command.CmdAddShape;
import command.CmdBringToBack;
import command.CmdBringToFront;
import command.CmdDeleteShapes;
import command.CmdDeselect;
import command.CmdSelect;
import command.CmdToBack;
import command.CmdToFront;
import command.CmdUpdateCircle;
import command.CmdUpdateDonut;
import command.CmdUpdateHexagon;
import command.CmdUpdateLine;
import command.CmdUpdatePoint;
import command.CmdUpdateRectangle;
import command.Command;
import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import gui.DlgCircleInput;
import gui.DlgDonutInput;
import gui.DlgHexagonInput;
import gui.DlgLineInput;
import gui.DlgPointInput;
import gui.DlgRectangleInput;
import model.DrawingModel;
import observer.Observer;
import observer.Subject;
import strategy.Context;
import strategy.FileSerialization;
import strategy.LogFile;
import view.FrmDrawing;

public class DrawingController implements Subject {
	private ArrayList<Observer> observers;
	private DrawingModel model;
	private FrmDrawing frame;
	private boolean isRedo;
	private Stack<Command> executedCommand;
	private Stack<Command> unexecutedCommand;
	private Color activeOuterColor = Color.black;
	private Color activeInnerColor = Color.white;
	private int currentState;
	private boolean clicked = false;
	private Point pt1;
	private Point pt2;

	private DefaultListModel<String> log;
	private Context context;
	private LogFile logFile;
	private String typeOfFile = null;
	private FileSerialization fileSerialization;

	public DrawingController(DrawingModel model, DefaultListModel<String> log) {
		this.model = model;
		this.log = log;
		this.observers = new ArrayList<>();
		this.executedCommand = new Stack<>();
		this.unexecutedCommand = new Stack<>();
		this.fileSerialization = new FileSerialization(model);
	}

	/** Connects the view; the log strategy and the observer both need the frame. */
	public void setFrame(FrmDrawing frame) {
		this.frame = frame;
		this.logFile = new LogFile(this, model, frame);
		addObserver(frame);
	}

	public DrawingModel getModel() {
		return model;
	}

	public void setActiveOuterColor(Color activeOuterColor) {
		this.activeOuterColor = activeOuterColor;
	}

	public void setActiveInnerColor(Color activeInnerColor) {
		this.activeInnerColor = activeInnerColor;
	}

	public void setCurrentState(int state) {
		this.currentState = state;
		notifyObservers();
	}

	public void draw(MouseEvent e, String s) {
		pt1 = new Point(e.getX(), e.getY());

		if ("point".equals(s)) {
			pt1 = new Point(e.getX(), e.getY(), activeOuterColor);
			DlgPointInput form = new DlgPointInput();
			form.setP(pt1);
			form.getCoordX().setEnabled(false);
			form.getCoordY().setEnabled(false);
			form.setOutColor(activeOuterColor);
			form.setVisible(true);

			if (form.isOk()) {
				execute(new CmdAddShape(form.getP(), model));
			}
		}

		if ("line".equals(s)) {
			if (clicked) {
				DlgLineInput form = new DlgLineInput();
				form.setP(pt1);
				form.setP2(pt2);
				form.getCoordX().setEnabled(false);
				form.getCoordY().setEnabled(false);
				form.getCoordX2().setEnabled(false);
				form.getCoordY2().setEnabled(false);
				form.setOutColor(activeOuterColor);
				form.setVisible(true);
				clicked = false;

				if (form.isOk()) {
					Line line = form.getL();
					execute(new CmdAddShape(line, model));
				}
			} else {
				pt2 = pt1;
				clicked = true;
			}
		}

		if ("circle".equals(s)) {
			DlgCircleInput form = new DlgCircleInput();
			form.setP(pt1);
			form.getCoordX().setEnabled(false);
			form.getCoordY().setEnabled(false);
			form.setOutColor(activeOuterColor);
			form.setInColor(activeInnerColor);
			form.setVisible(true);
			if (form.isOk()) {
				execute(new CmdAddShape(form.getC(), model));
			}
		}

		if ("hexagon".equals(s)) {
			DlgHexagonInput form = new DlgHexagonInput();
			form.setP(pt1);
			form.getCoordX().setEnabled(false);
			form.getCoordY().setEnabled(false);
			form.setOutColor(activeOuterColor);
			form.setInColor(activeInnerColor);
			form.setVisible(true);
			if (form.isOk()) {
				execute(new CmdAddShape(form.getHexagonAdapter(), model));
			}
		}

		if ("rectangle".equals(s)) {
			DlgRectangleInput form = new DlgRectangleInput();
			form.setP(pt1);
			form.getCoordX().setEnabled(false);
			form.getCoordY().setEnabled(false);
			form.setOutColor(activeOuterColor);
			form.setInColor(activeInnerColor);
			form.setVisible(true);
			if (form.isOk()) {
				execute(new CmdAddShape(form.getR(), model));
			}
		}

		if ("donut".equals(s)) {
			DlgDonutInput form = new DlgDonutInput();
			form.setP(pt1);
			form.getCoordX().setEnabled(false);
			form.getCoordY().setEnabled(false);
			form.setOutColor(activeOuterColor);
			form.setInColor(activeInnerColor);
			form.setVisible(true);
			if (form.isOk()) {
				execute(new CmdAddShape(form.getD(), model));
			}
		}

		if ("select".equals(s)) {
			for (int i = 0; i < model.getListOfShapes().size(); i++) {
				Shape shape = model.getListOfShapes().get(i);
				if (shape.contains(pt1.getX(), pt1.getY())) {
					if (shape.isSelected()) {
						execute(new CmdDeselect(shape));
					} else {
						execute(new CmdSelect(shape));
					}
					break;
				}
			}
		}
	}

	public void modify() {
		try {
			int selectedIndex = -1;
			for (Shape shape : model.getListOfShapes()) {
				if (shape.isSelected()) {
					selectedIndex = model.getListOfShapes().indexOf(shape);
					break;
				}
			}

			if (selectedIndex == -1) {
				JOptionPane.showMessageDialog(null, "No shape is selected", "Error", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Shape selectedShape = model.getListOfShapes().get(selectedIndex);

			if (selectedShape instanceof Point) {
				DlgPointInput form = new DlgPointInput();
				form.setP((Point) ((Point) selectedShape).clone());
				form.setVisible(true);

				if (form.isOk()) {
					form.getP().setSelected(true);
					execute(new CmdUpdatePoint((Point) selectedShape, form.getP()));
				}
			} else if (selectedShape instanceof Line) {
				DlgLineInput form = new DlgLineInput();
				form.setP(((Line) selectedShape).getStartPoint());
				form.setP2(((Line) selectedShape).getEndPoint());
				form.setVisible(true);

				if (form.isOk()) {
					form.getL().setSelected(true);
					execute(new CmdUpdateLine((Line) selectedShape, form.getL()));
				}
			} else if (selectedShape instanceof Donut) {
				DlgDonutInput form = new DlgDonutInput();
				form.setD((Donut) selectedShape);
				form.setVisible(true);

				if (form.isOk()) {
					form.getD().setSelected(true);
					execute(new CmdUpdateDonut((Donut) selectedShape, form.getD()));
				}
			} else if (selectedShape instanceof Circle) {
				DlgCircleInput form = new DlgCircleInput();
				form.setC((Circle) selectedShape);
				form.setVisible(true);

				if (form.isOk()) {
					form.getC().setSelected(true);
					execute(new CmdUpdateCircle((Circle) selectedShape, form.getC()));
				}
			} else if (selectedShape instanceof HexagonAdapter) {
				DlgHexagonInput form = new DlgHexagonInput();
				form.setHexagonAdapter((HexagonAdapter) selectedShape);
				form.setVisible(true);

				if (form.isOk()) {
					form.getHexagonAdapter().setSelected(true);
					execute(new CmdUpdateHexagon((HexagonAdapter) selectedShape, form.getHexagonAdapter()));
				}
			} else if (selectedShape instanceof Rectangle) {
				DlgRectangleInput form = new DlgRectangleInput();
				form.setR((Rectangle) selectedShape);
				form.setVisible(true);

				if (form.isOk()) {
					form.getR().setSelected(true);
					execute(new CmdUpdateRectangle((Rectangle) selectedShape, form.getR()));
				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null, "The shape could not be modified: " + ex.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	public boolean dlgConfirmDeletion() {
		return JOptionPane.showConfirmDialog(
				null,
				"Are you sure you want to delete?",
				"Confirm Deletion",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
	}

	public void delete() {
		if (model.isEmpty()) {
			return;
		}
		if (model.getSelectedShapes().isEmpty()) {
			JOptionPane.showMessageDialog(null, "No shape is selected", "Error", JOptionPane.ERROR_MESSAGE);
		} else if (dlgConfirmDeletion()) {
			for (Shape shape : model.getSelectedShapes()) {
				execute(new CmdDeleteShapes(shape, model));
			}
		}
	}

	public void execute(Command command) {
		if (!isRedo) {
			unexecutedCommand.clear();
		}
		command.execute();

		if (isRedo) {
			log.addElement("Redo");
		} else {
			log.addElement(command.getLog());
		}

		executedCommand.push(command);

		frame.getView().repaint();
		notifyObservers();
	}

	public void unexecute(Command command) {
		command.unexecute();
		log.addElement("Undo");

		unexecutedCommand.push(command);
		frame.getView().repaint();
		notifyObservers();
	}

	public void undoCommand() {
		if (!executedCommand.isEmpty()) {
			Command undoCommand = executedCommand.pop();
			unexecute(undoCommand);
			frame.getView().repaint();
		}
	}

	public void redoCommand() {
		if (!unexecutedCommand.isEmpty()) {
			Command redoCommand = unexecutedCommand.pop();
			isRedo = true;
			execute(redoCommand);
		}
		isRedo = false;
	}

	public void toFront() {
		if (model.getSelectedIndexes().isEmpty()) {
			return;
		}
		int index = model.getSelectedIndexes().get(0);
		Shape selectedShape = model.getShape(index);
		if (index == 0) {
			return;
		}
		execute(new CmdToFront(selectedShape, model));
	}

	public void toBack() {
		if (model.getSelectedIndexes().isEmpty()) {
			return;
		}
		int index = model.getSelectedIndexes().get(0);
		Shape selectedShape = model.getShape(index);
		if (index == model.getListOfShapes().size() - 1) {
			return;
		}
		execute(new CmdToBack(selectedShape, model));
	}

	public void bringToBack() {
		if (model.getSelectedIndexes().isEmpty()) {
			return;
		}
		int index = model.getSelectedIndexes().get(0);
		Shape selectedShape = model.getShape(index);
		execute(new CmdBringToBack(selectedShape, model));
	}

	public void bringToFront() {
		if (model.getSelectedIndexes().isEmpty()) {
			return;
		}
		int index = model.getSelectedIndexes().get(0);
		Shape selectedShape = model.getShape(index);
		execute(new CmdBringToFront(selectedShape, model));
	}

	public void openFile() {
		if (frame.getOpenFileChooser().showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
			File selectedFile = frame.getOpenFileChooser().getSelectedFile();
			String name = selectedFile.getName().toLowerCase();

			// Clear current state before opening new file
			model.clear();
			log.clear();
			executedCommand.clear();
			unexecutedCommand.clear();

			if (frame.getOpenFileChooser().getFileFilter().equals(frame.getLogFilter()) || name.endsWith(".txt")) {
				context = new Context(logFile);
				typeOfFile = "Log";
			} else {
				context = new Context(fileSerialization);
				typeOfFile = "Drawing";
			}

			context.openFile(selectedFile);
			frame.getView().repaint();
		}
		frame.getOpenFileChooser().setVisible(false);
		notifyObservers();
	}

	public void saveFile() {
		JFileChooser chooser = frame.getSaveFileChooser();
		if (chooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
			File selectedFile = chooser.getSelectedFile();
			String name = selectedFile.getName().toLowerCase();

			// Log filter or a .txt extension -> LogFile strategy
			if (chooser.getFileFilter().equals(frame.getLogFilter()) || name.endsWith(".txt")) {
				context = new Context(logFile);
			} else {
				context = new Context(fileSerialization);
			}

			context.saveFile(selectedFile);
		}
	}

	/** Executes all remaining commands from the loaded log at once. */
	public void readCommand() {
		logFile.readCommand();
	}

	/** Executes the next command from the loaded log. */
	public void readOneCommand() {
		logFile.readOneCommand();
	}

	public void addObserver(Observer observer) {
		observers.add(observer);
	}

	public void removeObserver(Observer observer) {
		observers.remove(observer);
	}

	public int numberOfSelectedShapes() {
		return model.getSelectedShapes().size();
	}

	public void notifyObservers() {
		for (Observer observer : observers) {
			observer.update(currentState, numberOfSelectedShapes(), model.getListOfShapes().size(),
					unexecutedCommand.size(), executedCommand.size(), log.size(), typeOfFile);
		}
	}
}
