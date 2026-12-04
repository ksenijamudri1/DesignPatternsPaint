package application;

import javax.swing.DefaultListModel;

import controller.DrawingController;
import model.DrawingModel;
import view.FrmDrawing;

public class Application {

	public static void main(String[] args) {
		DrawingModel model = new DrawingModel();
		DefaultListModel<String> log = new DefaultListModel<String>();

		DrawingController controller = new DrawingController(model, log);
		FrmDrawing frame = new FrmDrawing(controller, model, log);
		controller.setFrame(frame);

		frame.setSize(1200, 500);
		frame.setVisible(true);
	}
}
