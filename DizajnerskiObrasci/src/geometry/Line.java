package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Line extends Shape {

	private Point startPoint;
	private Point endPoint;

	public Line() {
	}

	public Line(Point startPoint, Point endPoint) {
		this.startPoint = startPoint;
		this.endPoint = endPoint;
	}

	public Line(Point startPoint, Point endPoint, boolean selected) {
		this(startPoint, endPoint);
		this.selected = selected;
	}

	public Line(Point startPoint, Point endPoint, Color outColor) {
		this(startPoint, endPoint);
		this.outColor = outColor;
	}

	public double length() {
		return startPoint.distance(endPoint.getX(), endPoint.getY());
	}

	public String toString() {
		return "line#" + "startPoint=[" + startPoint.getX() + "," + startPoint.getY() + "];endPoint=["
				+ endPoint.getX() + "," + endPoint.getY() + "];outerColor=[" + getOutColor().getRGB()
				+ "];selected[" + isSelected() + "]";
	}

	public static Line parse(String shape) {
		shape = shape.replace("line#", "");
		String[] parts = shape.split(";");

		String startStr = parts[0].split("=")[1].replace("[", "").replace("]", "");
		String[] startCoords = startStr.split(",");
		int x1 = Integer.parseInt(startCoords[0].trim());
		int y1 = Integer.parseInt(startCoords[1].trim());

		String endStr = parts[1].split("=")[1].replace("[", "").replace("]", "");
		String[] endCoords = endStr.split(",");
		int x2 = Integer.parseInt(endCoords[0].trim());
		int y2 = Integer.parseInt(endCoords[1].trim());

		int rgb = Integer.parseInt(parts[2].split("=")[1].replace("[", "").replace("]", "").trim());
		boolean selected = Boolean.parseBoolean(parts[3].replace("selected[", "").replace("]", "").trim());

		Point startPoint = new Point(x1, y1);
		Point endPoint = new Point(x2, y2);
		Color outerColor = new Color(rgb);

		Line l = new Line(startPoint, endPoint, outerColor);
		l.setSelected(selected);
		return l;
	}

	@Override
	public Shape clone() {
		Line line = new Line();
		line.setStartPoint(new Point(getStartPoint().getX(), getStartPoint().getY()));
		line.setEndPoint(new Point(getEndPoint().getX(), getEndPoint().getY()));
		line.setOutColor(getOutColor());
		line.setSelected(isSelected());

		return line;
	}

	public boolean equals(Object obj) {
		if (obj instanceof Line) {
			Line temporary = (Line) obj;
			return this.startPoint.equals(temporary.startPoint) && this.endPoint.equals(temporary.endPoint);
		}
		return false;
	}

	public boolean contains(int x, int y) {
		return this.startPoint.distance(x, y) + this.endPoint.distance(x, y) - length() <= 2;
	}

	public Point getStartPoint() {
		return startPoint;
	}

	public void setStartPoint(Point startPoint) {
		this.startPoint = startPoint;
	}

	public Point getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(Point endPoint) {
		this.endPoint = endPoint;
	}

	@Override
	public void draw(Graphics g) {
		g.setColor(outColor);
		g.drawLine(startPoint.getX(), startPoint.getY(), endPoint.getX(), endPoint.getY());
		if (selected) {
			g.setColor(Color.BLUE);
			g.drawRect(startPoint.getX() - 2, startPoint.getY() - 2, 4, 4);
			g.drawRect(endPoint.getX() - 2, endPoint.getY() - 2, 4, 4);
		}
	}

	@Override
	public void moveTo(int x, int y) {
		this.startPoint.moveTo(x, y);
	}

	@Override
	public void moveBy(int byX, int byY) {
		this.startPoint.moveBy(byX, byY);
	}

	@Override
	public int compareTo(Object o) {
		if (o instanceof Line)
			return (int) (this.length() - ((Line) o).length());
		return 0;
	}
}
