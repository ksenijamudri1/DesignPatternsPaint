package model;

import java.util.ArrayList;

import geometry.Shape;

public class DrawingModel {

	private ArrayList<Shape> listOfShapes = new ArrayList<Shape>();
	private ArrayList<Shape> selectedShapes = new ArrayList<>();

	public void addShape(Shape shape) {
		listOfShapes.add(0, shape);
	}

	public void addShapeAtIndex(Shape shape, int index) {
		listOfShapes.add(index, shape);
	}

	public void addAllShapes(ArrayList<Shape> allShapes) {
		listOfShapes.addAll(allShapes);
	}

	public void removeShape(Shape shape) {
		listOfShapes.remove(shape);
	}

	public Shape getShape(int index) {
		return listOfShapes.get(index);
	}

	public int getIndex(Shape shape) {
		return listOfShapes.indexOf(shape);
	}

	public ArrayList<Shape> getListOfShapes() {
		return listOfShapes;
	}

	public ArrayList<Shape> getSelectedShapes() {
		selectedShapes = new ArrayList<Shape>();
		for (Shape shape : listOfShapes) {
			if (shape.isSelected()) {
				selectedShapes.add(shape);
			}
		}
		return selectedShapes;
	}

	public ArrayList<Integer> getSelectedIndexes() {
		ArrayList<Integer> selectedIndexes = new ArrayList<>();

		if (listOfShapes != null) {
			for (int i = 0; i < listOfShapes.size(); i++) {
				if (listOfShapes.get(i).isSelected()) {
					selectedIndexes.add(i);
				}
			}
		}

		return selectedIndexes;
	}

	public boolean isEmpty() {
		return listOfShapes.isEmpty();
	}

	public void clear() {
		listOfShapes.clear();
		selectedShapes.clear();
	}
}
