package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Point extends Shape {
	private int x;
	private int y;

	public Point() {
	}

	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public Point(int x, int y, boolean selected) {
		this(x, y);
		this.selected = selected;
	}

	public Point(int x, int y, Color outColor) {
		this(x, y);
		this.outColor = outColor;
	}

	public Point(Point point, Color outColor) {
		this.x = point.getX();
		this.y = point.getY();
		this.outColor = outColor;
	}

	public double distance(int x2, int y2) {
		int dx = x2 - x;
		int dy = y2 - y;
		double d = Math.sqrt(dx * dx + dy * dy);
		return d;
	}

	public String toString() {
		return "point#" + "x=[" + x + "];y=[" + y + "];outerColor=[" + getOutColor().getRGB() + "];selected["
				+ isSelected() + "]";
	}

	public static Point parse(String shape) {
		shape = shape.replace("point#", "");
		String[] parts = shape.split(";");

		int x = Integer.parseInt(parts[0].split("=")[1].replace("[", "").replace("]", "").trim());
		int y = Integer.parseInt(parts[1].split("=")[1].replace("[", "").replace("]", "").trim());
		int rgb = Integer.parseInt(parts[2].split("=")[1].replace("[", "").replace("]", "").trim());
		boolean selected = Boolean.parseBoolean(parts[3].replace("selected[", "").replace("]", "").trim());

		Color outerColor = new Color(rgb);

		Point p = new Point(x, y, outerColor);
		p.setSelected(selected);
		return p;
	}

	@Override
	public Shape clone() {
		Point point = new Point(getX(), getY(), getOutColor());
		point.setSelected(isSelected());
		return point;
	}

	public boolean equals(Object obj) {
		if (obj instanceof Point) {
			Point temporary = (Point) obj;
			return this.x == temporary.x && this.y == temporary.y;
		}
		return false;
	}

	public boolean contains(int x, int y) {
		return this.distance(x, y) <= 2;
	}

	public void setX(int newX) {
		x = newX;
	}

	public void setY(int newY) {
		y = newY;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	@Override
	public void draw(Graphics g) {
		g.setColor(outColor);
		g.drawLine(x - 2, y, x + 2, y);
		g.drawLine(x, y - 2, x, y + 2);

		if (selected) {
			g.setColor(Color.BLUE);
			g.drawRect(x - 2, y - 2, 4, 4);
		}
	}

	@Override
	public void moveTo(int x, int y) {
		this.x = x;
		this.y = y;
	}

	@Override
	public void moveBy(int byX, int byY) {
		this.x += byX;
		this.y += byY;
	}

	@Override
	public int compareTo(Object o) {
		if (o instanceof Point)
			return (int) (this.distance(0, 0) - ((Point) o).distance(0, 0));
		return 0;
	}
}
