package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Circle extends Shape {

	private Point center;
	private int radius;
	protected Color inColor = Color.WHITE;

	public Circle() {
	}

	public Circle(Point center, int radius) {
		this.center = center;
		this.radius = radius;
	}

	public Circle(Point center, int radius, boolean selected) {
		this(center, radius);
		this.selected = selected;
	}

	public Circle(Point center, int radius, Color outColor, Color inColor) {
		this(center, radius);
		this.outColor = outColor;
		this.inColor = inColor;
	}

	public Color getInColor() {
		return inColor;
	}

	public void setInColor(Color inColor) {
		this.inColor = inColor;
	}

	public Color getOutColor() {
		return outColor;
	}

	public void setOutColor(Color outColor) {
		this.outColor = outColor;
	}

	public double circumference() {
		return 2 * radius * Math.PI;
	}

	public double area() {
		return radius * radius * Math.PI;
	}

	public String toString() {
		return "circle" + "#"
				+ "center=[" + center.getX() + "," + center.getY() + "]"
				+ ";radius=[" + radius + "]"
				+ ";innerColor=[" + inColor.getRGB() + "]"
				+ ";outerColor=[" + outColor.getRGB() + "]"
				+ ";selected[" + isSelected() + "]";
	}

	public static Circle parse(String shape) {
		shape = shape.replace("circle#", "");
		String[] params = shape.split(";");

		String centerStr = params[0].split("=")[1];
		centerStr = centerStr.replace("[", "").replace("]", "");
		String[] centerCoords = centerStr.split(",");
		int x = Integer.parseInt(centerCoords[0].trim());
		int y = Integer.parseInt(centerCoords[1].trim());

		int radius = Integer.parseInt(params[1].split("=")[1].replace("[", "").replace("]", "").trim());

		int innerRGB = Integer.parseInt(params[2].split("=")[1].replace("[", "").replace("]", "").trim());
		Color innerColor = new Color(innerRGB);

		int outerRGB = Integer.parseInt(params[3].split("=")[1].replace("[", "").replace("]", "").trim());
		Color outerColor = new Color(outerRGB);

		boolean selected = Boolean.parseBoolean(params[4].replace("selected[", "").replace("]", "").trim());

		Circle c = new Circle(new Point(x, y), radius, outerColor, innerColor);
		c.setSelected(selected);
		return c;
	}

	public boolean equals(Object obj) {
		if (obj instanceof Circle) {
			Circle temporary = (Circle) obj;
			return this.center.equals(temporary.center) && this.radius == temporary.radius;
		}
		return false;
	}

	public boolean contains(int x, int y) {
		return (this.center.distance(x, y) <= this.radius);
	}

	public boolean contains(Point p) {
		return (this.center.distance(p.getX(), p.getY()) <= radius);
	}

	public Point getCenter() {
		return center;
	}

	public void setCenter(Point center) {
		this.center = center;
	}

	public int getRadius() {
		return radius;
	}

	public void setRadius(int radius) throws Exception {
		if (radius < 0) {
			throw new Exception("radius ne moze biti negativan broj");
		}
		this.radius = radius;
	}

	public void draw(Graphics g) {
		g.setColor(inColor);
		g.fillOval(center.getX() - radius, center.getY() - radius, radius * 2, radius * 2);
		g.setColor(outColor);
		g.drawOval(center.getX() - radius, center.getY() - radius, radius * 2, radius * 2);

		if (selected) {
			g.setColor(Color.BLUE);
			g.drawRect(center.getX() - 2, center.getY() - 2, 4, 4);
			g.drawRect(center.getX() - 2 - radius, center.getY() - 2, 4, 4);
			g.drawRect(center.getX() - 2 + radius, center.getY() - 2, 4, 4);
			g.drawRect(center.getX() - 2, center.getY() - 2 - radius, 4, 4);
			g.drawRect(center.getX() - 2, center.getY() - 2 + radius, 4, 4);
		}
	}

	public void moveTo(int x, int y) {
		this.center.moveTo(x, y);
	}

	public void moveBy(int byX, int byY) {
		this.center.moveBy(byX, byY);
	}

	public int compareTo(Object o) {
		if (o instanceof Circle)
			return (int) (this.area() - ((Circle) o).area());
		return 0;
	}

	@Override
	public Shape clone() {
		Circle circle = new Circle();
		try {
			circle.setRadius(getRadius());
		} catch (Exception e) {
			e.printStackTrace();
		}
		circle.setCenter(new Point(center.getX(), center.getY()));
		circle.setInColor(getInColor());
		circle.setOutColor(getOutColor());
		circle.setSelected(isSelected());

		return circle;
	}
}
