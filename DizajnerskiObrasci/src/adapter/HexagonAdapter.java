package adapter;

import java.awt.Color;
import java.awt.Graphics;

import geometry.Point;
import geometry.Shape;
import hexagon.Hexagon;

public class HexagonAdapter extends Shape {
	private transient Hexagon hexagon;

	public HexagonAdapter() {
	}

	public HexagonAdapter(Point center, int radius) {
		this.hexagon = new Hexagon(center.getX(), center.getY(), radius);
	}

	public HexagonAdapter(Point center, int radius, Color innerColor, Color outerColor) {
		this(center, radius);
		this.hexagon.setAreaColor(innerColor);
		this.hexagon.setBorderColor(outerColor);
	}

	public HexagonAdapter(Hexagon hexagon, Color innerColor, Color outerColor) {
		this.hexagon = hexagon;
		this.hexagon.setAreaColor(innerColor);
		this.hexagon.setBorderColor(outerColor);
	}

	public Hexagon getHexagon() {
		return hexagon;
	}

	public void setHexagon(Hexagon h) {
		this.hexagon = h;
	}

	@Override
	public void moveTo(int x, int y) {
		hexagon.setX(x);
		hexagon.setY(y);
	}

	@Override
	public void moveBy(int byX, int byY) {
		hexagon.setX(hexagon.getX() + byX);
		hexagon.setY(hexagon.getY() + byY);
	}

	@Override
	public int compareTo(Object o) {
		if (o instanceof HexagonAdapter) {
			return hexagon.getR() - ((HexagonAdapter) o).hexagon.getR();
		}
		return 0;
	}

	@Override
	public boolean contains(int x, int y) {
		return this.hexagon.doesContain(x, y);
	}

	@Override
	public void setSelected(boolean selected) {
		this.selected = selected;
		this.hexagon.setSelected(selected);
	}

	@Override
	public boolean isSelected() {
		return this.hexagon.isSelected();
	}

	public void setInnerColor(Color innerColor) {
		this.hexagon.setAreaColor(innerColor);
	}

	public void setOuterColor(Color outerColor) {
		this.hexagon.setBorderColor(outerColor);
	}

	public Color getInnerColor() {
		return this.hexagon.getAreaColor();
	}

	public Color getOuterColor() {
		return this.hexagon.getBorderColor();
	}

	public boolean equals(Object obj) {
		if (obj instanceof HexagonAdapter) {
			HexagonAdapter hexagonAdapter = (HexagonAdapter) obj;
			return hexagon.getX() == hexagonAdapter.hexagon.getX()
					&& hexagon.getY() == hexagonAdapter.hexagon.getY()
					&& hexagon.getR() == hexagonAdapter.hexagon.getR();
		}
		return false;
	}

	public static HexagonAdapter parse(String shape) {
		shape = shape.replace("hexagon#", "");
		String[] params = shape.split(";");
		String centerStr = params[0].split("=")[1];
		centerStr = centerStr.replace("[", "").replace("]", "");
		String[] centerCoords = centerStr.split(",");
		int x = Integer.parseInt(centerCoords[0].trim());
		int y = Integer.parseInt(centerCoords[1].trim());
		int r = Integer.parseInt(params[1].split("=")[1].replace("[", "").replace("]", "").trim());
		int innerRGB = Integer.parseInt(params[2].split("=")[1].replace("[", "").replace("]", "").trim());
		Color innerColor = new Color(innerRGB);
		int outerRGB = Integer.parseInt(params[3].split("=")[1].replace("[", "").replace("]", "").trim());
		Color outerColor = new Color(outerRGB);
		boolean selected = Boolean.parseBoolean(params[4].replace("selected[", "").replace("]", "").trim());

		HexagonAdapter h = new HexagonAdapter(new Point(x, y), r, innerColor, outerColor);
		h.setSelected(selected);
		return h;
	}

	@Override
	public Shape clone() {
		HexagonAdapter hexagon = new HexagonAdapter(new Point(getHexagon().getX(), getHexagon().getY()),
				getHexagon().getR());
		hexagon.setOuterColor(getOuterColor());
		hexagon.setInnerColor(getInnerColor());
		hexagon.setSelected(isSelected());

		return hexagon;
	}

	@Override
	public void draw(Graphics g) {
		this.hexagon.paint(g);
	}

	public String toString() {
		return "hexagon" + "#" + "center=[" + hexagon.getX() + "," + hexagon.getY() + "];radius=["
				+ hexagon.getR() + "];innerColor=[" + hexagon.getAreaColor().getRGB() + "];outerColor=["
				+ hexagon.getBorderColor().getRGB() + "];selected[" + isSelected() + "]";
	}

	/** Hexagon from hexagon.jar is not Serializable, so its state is written manually. */
	private void writeObject(java.io.ObjectOutputStream out) throws java.io.IOException {
		out.defaultWriteObject();
		out.writeInt(hexagon.getX());
		out.writeInt(hexagon.getY());
		out.writeInt(hexagon.getR());
		out.writeObject(hexagon.getAreaColor());
		out.writeObject(hexagon.getBorderColor());
		out.writeBoolean(hexagon.isSelected());
	}

	private void readObject(java.io.ObjectInputStream in) throws java.io.IOException, ClassNotFoundException {
		in.defaultReadObject();
		int x = in.readInt();
		int y = in.readInt();
		int r = in.readInt();
		Color inner = (Color) in.readObject();
		Color outer = (Color) in.readObject();
		boolean wasSelected = in.readBoolean();
		hexagon = new Hexagon(x, y, r);
		hexagon.setAreaColor(inner);
		hexagon.setBorderColor(outer);
		hexagon.setSelected(wasSelected);
	}
}
