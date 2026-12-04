package geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

public class Donut extends Circle {

	private int innerRadius;

	public int getInnerRadius() {
		return innerRadius;
	}

	public void setInnerRadius(int innerRadius) {
		this.innerRadius = innerRadius;
	}

	public Donut() {
	}

	public Donut(Point center, int radius, int innerRadius) {
		super(center, radius);
		this.innerRadius = innerRadius;
	}

	public Donut(Point center, int radius, int innerRadius, boolean selected) {
		super(center, radius, selected);
		this.innerRadius = innerRadius;
	}

	public Donut(Point center, int radius, int innerRadius, Color outColor, Color inColor) {
		super(center, radius, outColor, inColor);
		this.setInnerRadius(innerRadius);
	}

	public double circumference() {
		return super.circumference() + 2 * innerRadius * Math.PI;
	}

	public double area() {
		return super.area() - innerRadius * innerRadius * Math.PI;
	}

	public String toString() {
		return "donut#"
				+ "center=[" + super.getCenter().getX() + "," + super.getCenter().getY() + "];"
				+ "radius=[" + super.getRadius() + "];"
				+ "innerRadius=[" + innerRadius + "];"
				+ "innerColor=[" + inColor.getRGB() + "];"
				+ "outerColor=[" + outColor.getRGB() + "];"
				+ "selected[" + isSelected() + "]";
	}

	public static Donut parse(String shape) {
		shape = shape.replace("donut#", "");
		String[] params = shape.split(";");

		String centerStr = params[0].split("=")[1];
		centerStr = centerStr.replace("[", "").replace("]", "");
		String[] centerCoords = centerStr.split(",");
		int x = Integer.parseInt(centerCoords[0].trim());
		int y = Integer.parseInt(centerCoords[1].trim());

		int radius = Integer.parseInt(params[1].split("=")[1].replace("[", "").replace("]", "").trim());
		int innerRadius = Integer.parseInt(params[2].split("=")[1].replace("[", "").replace("]", "").trim());

		int innerRGB = Integer.parseInt(params[3].split("=")[1].replace("[", "").replace("]", "").trim());
		Color innerColor = new Color(innerRGB);

		int outerRGB = Integer.parseInt(params[4].split("=")[1].replace("[", "").replace("]", "").trim());
		Color outerColor = new Color(outerRGB);

		boolean selected = Boolean.parseBoolean(params[5].replace("selected[", "").replace("]", "").trim());

		Donut d = new Donut(new Point(x, y), radius, innerRadius, outerColor, innerColor);
		d.setSelected(selected);
		return d;
	}

	@Override
	public Shape clone() {
		Donut donut = new Donut(new Point(getCenter().getX(), getCenter().getY()), getRadius(), getInnerRadius(),
				getOutColor(), getInColor());
		donut.setSelected(isSelected());
		return donut;
	}

	public boolean equals(Object obj) {
		if (obj instanceof Donut) {
			Donut temporary = (Donut) obj;
			return getCenter().equals(temporary.getCenter())
					&& getRadius() == temporary.getRadius()
					&& innerRadius == temporary.getInnerRadius();
		}
		return false;
	}

	/** Only the filled ring counts, the hole is not part of the donut. */
	public boolean contains(int x, int y) {
		return super.contains(x, y) && getCenter().distance(x, y) >= innerRadius;
	}

	public boolean contains(Point p) {
		return this.contains(p.getX(), p.getY());
	}

	public void draw(Graphics g) {
		Graphics2D g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		Ellipse2D outerCircle = new Ellipse2D.Double(getCenter().getX() - getRadius(),
				getCenter().getY() - getRadius(), 2 * getRadius(), 2 * getRadius());
		Ellipse2D innerCircle = new Ellipse2D.Double(getCenter().getX() - innerRadius,
				getCenter().getY() - innerRadius, 2 * innerRadius, 2 * innerRadius);

		// Subtracting the inner circle leaves a transparent hole
		Area donutArea = new Area(outerCircle);
		donutArea.subtract(new Area(innerCircle));
		g2d.setColor(inColor);
		g2d.fill(donutArea);

		g2d.setColor(outColor);
		g2d.drawOval(getCenter().getX() - getRadius(), getCenter().getY() - getRadius(), getRadius() * 2,
				getRadius() * 2);
		g2d.drawOval(getCenter().getX() - innerRadius, getCenter().getY() - innerRadius, innerRadius * 2,
				innerRadius * 2);

		if (selected) {
			g.setColor(Color.BLUE);
			g.drawRect(getCenter().getX() - innerRadius - 2, getCenter().getY() - 2, 4, 4);
			g.drawRect(getCenter().getX() + innerRadius - 2, getCenter().getY() - 2, 4, 4);
			g.drawRect(getCenter().getX() - 2, getCenter().getY() - innerRadius - 2, 4, 4);
			g.drawRect(getCenter().getX() - 2, getCenter().getY() + innerRadius - 2, 4, 4);
		}
	}

	public int compareTo(Object o) {
		if (o instanceof Donut)
			return (int) (this.area() - ((Donut) o).area());
		return 0;
	}
}
