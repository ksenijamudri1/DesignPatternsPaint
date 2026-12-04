package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import geometry.Point;
import geometry.Rectangle;

public class DlgRectangleInput extends JDialog {
	private JTextField txtX;
	private JTextField txtY;
	private Color outColor = Color.BLACK;
	private Color inColor = Color.WHITE;
	private Point p;
	private Rectangle r;
	private boolean ok;
	private JTextField txtWidth;
	private JTextField txtOuterColor;
	private JTextField txtInnerColor;
	private JTextField txtHeight;

	public void setP(Point p) {
		this.p = p;
		this.txtX.setText(Integer.toString(p.getX()));
		this.txtY.setText(Integer.toString(p.getY()));
	}

	public boolean isOk() {
		return ok;
	}

	public void setOk(boolean ok) {
		this.ok = ok;
	}

	public void setInColor(Color inColor) {
		this.inColor = inColor;
		if (txtInnerColor != null) {
			txtInnerColor.setText(inColor.toString());
		}
	}

	public void setOutColor(Color outColor) {
		this.outColor = outColor;
		if (txtOuterColor != null) {
			txtOuterColor.setText(outColor.toString());
		}
	}

	public Rectangle getR() {
		return r;
	}

	public void setR(Rectangle r) {
		this.r = r;
		this.txtX.setText(Integer.toString(r.getUpperLeftPoint().getX()));
		this.txtY.setText(Integer.toString(r.getUpperLeftPoint().getY()));
		this.txtWidth.setText(Integer.toString(r.getWidth()));
		this.txtHeight.setText(Integer.toString(r.getHeight()));
		this.outColor = r.getOutColor();
		this.inColor = r.getInColor();
		txtOuterColor.setText(outColor.toString());
		txtInnerColor.setText(inColor.toString());
	}

	public JTextField getCoordX() {
		return txtX;
	}

	public JTextField getCoordY() {
		return txtY;
	}

	public DlgRectangleInput() {
		setSize(450, 300);
		setModal(true);

		JPanel panel = new JPanel();
		setTitle("IT15-2022-Ksenija-Mudri");
		getContentPane().add(panel, BorderLayout.CENTER);
		GridBagLayout gbl_panel = new GridBagLayout();
		gbl_panel.columnWidths = new int[] { 0, 0, 0 };
		gbl_panel.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0, 0 };
		gbl_panel.columnWeights = new double[] { 1.0, 1.0, Double.MIN_VALUE };
		gbl_panel.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		panel.setLayout(gbl_panel);

		JLabel lblX = new JLabel("X");
		GridBagConstraints gbc_lblX = new GridBagConstraints();
		gbc_lblX.anchor = GridBagConstraints.EAST;
		gbc_lblX.insets = new Insets(0, 0, 5, 5);
		gbc_lblX.gridx = 0;
		gbc_lblX.gridy = 0;
		panel.add(lblX, gbc_lblX);

		txtX = new JTextField();
		GridBagConstraints gbc_txtX = new GridBagConstraints();
		gbc_txtX.anchor = GridBagConstraints.WEST;
		gbc_txtX.insets = new Insets(0, 0, 5, 0);
		gbc_txtX.gridx = 1;
		gbc_txtX.gridy = 0;
		panel.add(txtX, gbc_txtX);
		txtX.setColumns(10);

		JLabel lblY = new JLabel("Y");
		GridBagConstraints gbc_lblY = new GridBagConstraints();
		gbc_lblY.anchor = GridBagConstraints.EAST;
		gbc_lblY.insets = new Insets(0, 0, 5, 5);
		gbc_lblY.gridx = 0;
		gbc_lblY.gridy = 1;
		panel.add(lblY, gbc_lblY);

		txtY = new JTextField();
		GridBagConstraints gbc_txtY = new GridBagConstraints();
		gbc_txtY.anchor = GridBagConstraints.WEST;
		gbc_txtY.insets = new Insets(0, 0, 5, 0);
		gbc_txtY.gridx = 1;
		gbc_txtY.gridy = 1;
		panel.add(txtY, gbc_txtY);
		txtY.setColumns(10);

		JLabel lblWidth = new JLabel("Width");
		GridBagConstraints gbc_lblWidth = new GridBagConstraints();
		gbc_lblWidth.anchor = GridBagConstraints.EAST;
		gbc_lblWidth.insets = new Insets(0, 0, 5, 5);
		gbc_lblWidth.gridx = 0;
		gbc_lblWidth.gridy = 2;
		panel.add(lblWidth, gbc_lblWidth);

		txtWidth = new JTextField();
		GridBagConstraints gbc_txtWidth = new GridBagConstraints();
		gbc_txtWidth.anchor = GridBagConstraints.WEST;
		gbc_txtWidth.insets = new Insets(0, 0, 5, 0);
		gbc_txtWidth.gridx = 1;
		gbc_txtWidth.gridy = 2;
		panel.add(txtWidth, gbc_txtWidth);
		txtWidth.setColumns(10);

		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setOk(false);
				setVisible(false);
			}
		});

		JButton btnOk = new JButton("OK");
		btnOk.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if (txtX.getText().isEmpty() || txtY.getText().isEmpty() || txtWidth.getText().isEmpty()
							|| txtHeight.getText().isEmpty())
						throw new IllegalArgumentException("All fields must be entered");

					if (Integer.parseInt(txtX.getText()) < 0 || Integer.parseInt(txtY.getText()) < 0
							|| Integer.parseInt(txtWidth.getText()) < 0 || Integer.parseInt(txtHeight.getText()) < 0)
						throw new IllegalArgumentException("Invalid Argument");

					setP(new Point(Integer.parseInt(txtX.getText()), Integer.parseInt(txtY.getText()), outColor));
					setR(new Rectangle(p, Integer.parseInt(txtWidth.getText()),
							Integer.parseInt(txtHeight.getText()), outColor, inColor));

					ok = true;
					setVisible(false);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		JButton btnInnerColor = new JButton("Area color");
		btnInnerColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color chosen = JColorChooser.showDialog(null, "Choose a color", inColor);
				if (chosen != null) {
					setInColor(chosen);
				}
			}
		});

		JButton btnOuterColor = new JButton("Line color");
		btnOuterColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color chosen = JColorChooser.showDialog(null, "Choose a color", outColor);
				if (chosen != null) {
					setOutColor(chosen);
				}
			}
		});

		JLabel lblHeight = new JLabel("Height");
		GridBagConstraints gbc_lblHeight = new GridBagConstraints();
		gbc_lblHeight.insets = new Insets(0, 0, 5, 5);
		gbc_lblHeight.anchor = GridBagConstraints.EAST;
		gbc_lblHeight.gridx = 0;
		gbc_lblHeight.gridy = 3;
		panel.add(lblHeight, gbc_lblHeight);

		txtHeight = new JTextField();
		GridBagConstraints gbc_txtHeight = new GridBagConstraints();
		gbc_txtHeight.anchor = GridBagConstraints.WEST;
		gbc_txtHeight.insets = new Insets(0, 0, 5, 0);
		gbc_txtHeight.gridx = 1;
		gbc_txtHeight.gridy = 3;
		panel.add(txtHeight, gbc_txtHeight);
		txtHeight.setColumns(10);

		GridBagConstraints gbc_btnOuterColor = new GridBagConstraints();
		gbc_btnOuterColor.anchor = GridBagConstraints.EAST;
		gbc_btnOuterColor.insets = new Insets(0, 0, 5, 5);
		gbc_btnOuterColor.gridx = 0;
		gbc_btnOuterColor.gridy = 4;
		panel.add(btnOuterColor, gbc_btnOuterColor);

		txtOuterColor = new JTextField();
		txtOuterColor.setEnabled(false);
		txtOuterColor.setText("Black");
		GridBagConstraints gbc_txtOuterColor = new GridBagConstraints();
		gbc_txtOuterColor.anchor = GridBagConstraints.WEST;
		gbc_txtOuterColor.insets = new Insets(0, 0, 5, 0);
		gbc_txtOuterColor.gridx = 1;
		gbc_txtOuterColor.gridy = 4;
		panel.add(txtOuterColor, gbc_txtOuterColor);
		txtOuterColor.setColumns(10);

		GridBagConstraints gbc_btnInnerColor = new GridBagConstraints();
		gbc_btnInnerColor.anchor = GridBagConstraints.EAST;
		gbc_btnInnerColor.insets = new Insets(0, 0, 5, 5);
		gbc_btnInnerColor.gridx = 0;
		gbc_btnInnerColor.gridy = 5;
		panel.add(btnInnerColor, gbc_btnInnerColor);

		txtInnerColor = new JTextField();
		txtInnerColor.setEnabled(false);
		txtInnerColor.setText("White");
		GridBagConstraints gbc_txtInnerColor = new GridBagConstraints();
		gbc_txtInnerColor.anchor = GridBagConstraints.WEST;
		gbc_txtInnerColor.insets = new Insets(0, 0, 5, 0);
		gbc_txtInnerColor.gridx = 1;
		gbc_txtInnerColor.gridy = 5;
		panel.add(txtInnerColor, gbc_txtInnerColor);
		txtInnerColor.setColumns(10);

		GridBagConstraints gbc_btnOk = new GridBagConstraints();
		gbc_btnOk.anchor = GridBagConstraints.EAST;
		gbc_btnOk.insets = new Insets(0, 0, 0, 5);
		gbc_btnOk.gridx = 0;
		gbc_btnOk.gridy = 6;
		panel.add(btnOk, gbc_btnOk);

		GridBagConstraints gbc_btnCancel = new GridBagConstraints();
		gbc_btnCancel.anchor = GridBagConstraints.WEST;
		gbc_btnCancel.gridx = 1;
		gbc_btnCancel.gridy = 6;
		panel.add(btnCancel, gbc_btnCancel);
	}
}
