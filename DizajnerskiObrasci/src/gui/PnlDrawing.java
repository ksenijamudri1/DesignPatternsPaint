package gui;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import geometry.Shape;

public class PnlDrawing extends JPanel {

	private List<Shape> shapes = new ArrayList<Shape>();

	public PnlDrawing() {
		super();
		setBorder(new LineBorder(new Color(0, 0, 0), 3));
		setBackground(new Color(255, 255, 255));
	}

	public void setList(List<Shape> shapes) {
		this.shapes = shapes;
	}

	public void paint(Graphics g) {
		super.paint(g);

		if (shapes != null) {
			List<Shape> reversedShapes = new ArrayList<>(shapes);
			Collections.reverse(reversedShapes);

			for (Shape shape : reversedShapes) {
				shape.draw(g);
			}
		}
	}
}
