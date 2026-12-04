package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Rectangle extends Shape {

	private Point upperLeftPoint;
	private int width;
	private int height;
	private Color inColor = Color.WHITE;
	private Color outColor = Color.black;

	public Color getOutColor() {
		return outColor;
	}

	public void setOutColor(Color outColor) {
		this.outColor = outColor;
	}

	public Color getInColor() {
		return inColor;
	}

	public void setInColor(Color inColor) {
		this.inColor = inColor;
	}

	public Rectangle() {
	}

	public Rectangle(Point upperLeftPoint, int width, int height) {
		this.upperLeftPoint = upperLeftPoint;
		this.width = width;
		this.height = height;
	}

	public Rectangle(Point upperLeftPoint, int width, int height, boolean selected) {
		this(upperLeftPoint, width, height);
		this.selected = selected;
	}

	public Rectangle(Point upperLeftPoint, int width, int height, Color outColor, Color inColor) {
		this(upperLeftPoint, width, height);
		this.outColor = outColor;
		this.inColor = inColor;
	}

	public int area() {
		return width * height;
	}

	public int circumference() {
		return (2 * width + 2 * height);
	}

	public String toString() {
		return "rectangle#" + "upperLeftPoint=[" + upperLeftPoint.getX() + "," + upperLeftPoint.getY()
				+ "];width=[" + width + "];height=[" + height + "];innerColor=[" + getInColor().getRGB()
				+ "];outerColor=[" + getOutColor().getRGB() + "];selected[" + isSelected() + "]";
	}

	public static Rectangle parse(String shape) {
		shape = shape.replace("rectangle#", "");
		String[] parts = shape.split(";");

		String upperLeftStr = parts[0].split("=")[1].replace("[", "").replace("]", "");
		String[] upperLeftCoords = upperLeftStr.split(",");
		int x = Integer.parseInt(upperLeftCoords[0].trim());
		int y = Integer.parseInt(upperLeftCoords[1].trim());

		int width = Integer.parseInt(parts[1].split("=")[1].replace("[", "").replace("]", "").trim());
		int height = Integer.parseInt(parts[2].split("=")[1].replace("[", "").replace("]", "").trim());
		int innerRGB = Integer.parseInt(parts[3].split("=")[1].replace("[", "").replace("]", "").trim());
		int outerRGB = Integer.parseInt(parts[4].split("=")[1].replace("[", "").replace("]", "").trim());
		boolean selected = Boolean.parseBoolean(parts[5].replace("selected[", "").replace("]", "").trim());

		Color innerColor = new Color(innerRGB);
		Color outerColor = new Color(outerRGB);

		Rectangle r = new Rectangle(new Point(x, y), width, height, outerColor, innerColor);
		r.setSelected(selected);
		return r;
	}

	@Override
	public Shape clone() {
		Rectangle rectangle = new Rectangle(new Point(getUpperLeftPoint().getX(), getUpperLeftPoint().getY()),
				getWidth(), getHeight());
		rectangle.setOutColor(getOutColor());
		rectangle.setInColor(getInColor());
		rectangle.setSelected(isSelected());

		return rectangle;
	}

	public boolean equals(Object obj) {
		if (obj instanceof Rectangle) {
			Rectangle temporary = (Rectangle) obj;
			return this.upperLeftPoint.equals(temporary.upperLeftPoint) && this.width == temporary.width
					&& this.height == temporary.height;
		}
		return false;
	}

	public boolean contains(int x, int y) {
		return (x >= upperLeftPoint.getX()
				&& x <= upperLeftPoint.getX() + width
				&& y >= upperLeftPoint.getY()
				&& y <= upperLeftPoint.getY() + height);
	}

	public Point getUpperLeftPoint() {
		return upperLeftPoint;
	}

	public void setUpperLeftPoint(Point upperLeftPoint) {
		this.upperLeftPoint = upperLeftPoint;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	@Override
	public void draw(Graphics g) {
		g.setColor(inColor);
		g.fillRect(upperLeftPoint.getX(), upperLeftPoint.getY(), width, height);
		g.setColor(outColor);
		g.drawRect(upperLeftPoint.getX(), upperLeftPoint.getY(), width, height);

		if (selected) {
			g.setColor(Color.BLUE);
			g.drawRect(upperLeftPoint.getX() - 2, upperLeftPoint.getY() - 2, 4, 4);
			g.drawRect(upperLeftPoint.getX() - 2 + width, upperLeftPoint.getY() - 2, 4, 4);
			g.drawRect(upperLeftPoint.getX() - 2, upperLeftPoint.getY() - 2 + height, 4, 4);
			g.drawRect(upperLeftPoint.getX() - 2 + width, upperLeftPoint.getY() - 2 + height, 4, 4);
		}
	}

	@Override
	public void moveTo(int x, int y) {
		this.upperLeftPoint.moveTo(x, y);
	}

	@Override
	public void moveBy(int byX, int byY) {
		this.upperLeftPoint.moveBy(byX, byY);
	}

	public int compareTo(Object o) {
		if (o instanceof Rectangle)
			return (int) (this.area() - ((Rectangle) o).area());
		return 0;
	}
}
