package strategy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import javax.swing.DefaultListModel;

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
import controller.DrawingController;
import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import model.DrawingModel;
import view.FrmDrawing;

/** Saves the command log to a text file and replays a loaded log command by command. */
public class LogFile implements Strategy {
	private DrawingModel model;
	private DrawingController controller;
	private FrmDrawing frame;
	private List<String> logLines = new ArrayList<>();
	private int currentLogLineIndex = 0;

	public LogFile(DrawingController controller, DrawingModel model, FrmDrawing frame) {
		this.controller = controller;
		this.model = model;
		this.frame = frame;
	}

	@Override
	public void saveFile(File file) {
		try {
			String path = file.getAbsolutePath();
			if (!path.toLowerCase().endsWith(".txt")) {
				path += ".txt";
			}
			BufferedWriter writer = new BufferedWriter(new FileWriter(path));
			DefaultListModel<String> defaultListModel = frame.getDefaultListLogModel();
			for (int index = 0; index < defaultListModel.size(); index++) {
				writer.write(defaultListModel.getElementAt(index).toString());
				writer.newLine();
			}
			writer.flush();
			writer.close();
		} catch (Exception exception) {
			System.out.println("Error while saving the log: " + exception.getMessage());
		}
	}

	@Override
	public void openFile(File file) {
		try {
			frame.getDefaultListLogModel().clear();
			logLines.clear();
			currentLogLineIndex = 0;
			BufferedReader localReader = new BufferedReader(new FileReader(file));
			String line;
			while ((line = localReader.readLine()) != null) {
				logLines.add(line);
			}
			localReader.close();
		} catch (Exception exception) {
			System.out.println("Error while opening the log: " + exception.getMessage());
		}
	}

	/** Executes all remaining commands from the loaded log. */
	public void readCommand() {
		try {
			while (currentLogLineIndex < logLines.size()) {
				String line = logLines.get(currentLogLineIndex);
				currentLogLineIndex++;
				executeLogLine(line.trim());
				frame.getView().repaint();
			}
			controller.notifyObservers();
		} catch (Exception e) {
			System.out.println("readCommand error: ");
			e.printStackTrace();
		}
	}

	/** Executes the next non-empty command from the loaded log. */
	public void readOneCommand() {
		try {
			while (currentLogLineIndex < logLines.size()) {
				String line = logLines.get(currentLogLineIndex);
				currentLogLineIndex++;
				String trimmed = line.trim();
				if (!trimmed.isEmpty()) {
					executeLogLine(trimmed);
					frame.getView().repaint();
					break;
				}
			}
			controller.notifyObservers();
		} catch (Exception e) {
			System.out.println("readOneCommand error: " + e.getMessage());
		}
	}

	private void executeLogLine(String line) {
		Command cmd = null;
		if (line.startsWith("addShape_execute:")) {
			String shapeStr = line.replace("addShape_execute:", "");
			Shape shape = parseShape(shapeStr);
			if (shape != null) {
				cmd = new CmdAddShape(shape, model);
			}
		} else if (line.startsWith("selected:")) {
			String shapeStr = line.replace("selected:", "");
			Shape shape = findShapeInModel(shapeStr);
			if (shape != null) {
				cmd = new CmdSelect(shape);
			}
		} else if (line.startsWith("deselected:")) {
			String shapeStr = line.replace("deselected:", "");
			Shape shape = findShapeInModel(shapeStr);
			if (shape != null) {
				cmd = new CmdDeselect(shape);
			}
		} else if (line.startsWith("delete_execute:")) {
			String shapeStr = line.replace("delete_execute:", "");
			Shape shape = findShapeInModel(shapeStr);
			if (shape != null) {
				cmd = new CmdDeleteShapes(shape, model);
			}
		} else if (line.startsWith("update_execute:")) {
			String part = line.replace("update_execute:", "");
			String[] versions = part.split("/");
			if (versions.length == 2) {
				Shape oldShape = findShapeInModel(versions[0]);
				Shape newVersion = parseShape(versions[1]);
				if (oldShape != null && newVersion != null) {
					executeSpecificUpdate(oldShape, newVersion, line);
					return;
				}
			}
		} else if (line.startsWith("tofront_execute:")) {
			String shapeStr = line.replace("tofront_execute:", "");
			Shape shape = findShapeInModel(shapeStr);
			if (shape != null) {
				cmd = new CmdToFront(shape, model);
			}
		} else if (line.startsWith("toback_execute:")) {
			String shapeStr = line.replace("toback_execute:", "");
			Shape shape = findShapeInModel(shapeStr);
			if (shape != null) {
				cmd = new CmdToBack(shape, model);
			}
		} else if (line.startsWith("bringtofront_execute:")) {
			String shapeStr = line.replace("bringtofront_execute:", "");
			Shape shape = findShapeInModel(shapeStr);
			if (shape != null) {
				cmd = new CmdBringToFront(shape, model);
			}
		} else if (line.startsWith("bringtoback_execute:")) {
			String shapeStr = line.replace("bringtoback_execute:", "");
			Shape shape = findShapeInModel(shapeStr);
			if (shape != null) {
				cmd = new CmdBringToBack(shape, model);
			}
		} else if (line.equalsIgnoreCase("undo")) {
			controller.undoCommand();
		} else if (line.equalsIgnoreCase("redo")) {
			controller.redoCommand();
		}

		if (cmd != null) {
			cmd.setLog(line);
			controller.execute(cmd);
		}
	}

	/** Removes the selection flag so a shape can be found regardless of whether it is selected. */
	private String cleanShapeString(String str) {
		if (str == null)
			return "";
		return str.replaceAll(";selected\\[(true|false)\\]", "").trim();
	}

	private Shape findShapeInModel(String shapeStr) {
		String cleanTarget = cleanShapeString(shapeStr);
		for (Shape s : model.getListOfShapes()) {
			if (cleanShapeString(s.toString()).equals(cleanTarget)) {
				return s;
			}
		}
		return null;
	}

	private void executeSpecificUpdate(Shape oldShape, Shape newVersion, String line) {
		Command cmd = null;
		if (oldShape instanceof Point && newVersion instanceof Point) {
			cmd = new CmdUpdatePoint((Point) oldShape, (Point) newVersion);
		} else if (oldShape instanceof Line && newVersion instanceof Line) {
			cmd = new CmdUpdateLine((Line) oldShape, (Line) newVersion);
		} else if (oldShape instanceof Circle && newVersion instanceof Circle) {
			if (oldShape instanceof Donut && newVersion instanceof Donut) {
				cmd = new CmdUpdateDonut((Donut) oldShape, (Donut) newVersion);
			} else {
				cmd = new CmdUpdateCircle((Circle) oldShape, (Circle) newVersion);
			}
		} else if (oldShape instanceof Rectangle && newVersion instanceof Rectangle) {
			cmd = new CmdUpdateRectangle((Rectangle) oldShape, (Rectangle) newVersion);
		} else if (oldShape instanceof HexagonAdapter && newVersion instanceof HexagonAdapter) {
			cmd = new CmdUpdateHexagon((HexagonAdapter) oldShape, (HexagonAdapter) newVersion);
		}
		if (cmd != null) {
			cmd.setLog(line);
			controller.execute(cmd);
		}
	}

	public Shape parseShape(String cmd) {
		Map<String, Function<String, Shape>> shapeParsers = new HashMap<>();
		shapeParsers.put("point#", Point::parse);
		shapeParsers.put("line#", Line::parse);
		shapeParsers.put("circle#", Circle::parse);
		shapeParsers.put("donut#", Donut::parse);
		shapeParsers.put("rectangle#", Rectangle::parse);
		shapeParsers.put("hexagon#", HexagonAdapter::parse);

		for (Map.Entry<String, Function<String, Shape>> parser : shapeParsers.entrySet()) {
			if (cmd.startsWith(parser.getKey())) {
				return parser.getValue().apply(cmd);
			}
		}
		return null;
	}
}
