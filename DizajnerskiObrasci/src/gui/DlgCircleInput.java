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

import geometry.Circle;
import geometry.Point;

public class DlgCircleInput extends JDialog {
	private Point p;
	private Circle c;

	private JTextField txtX;
	private JTextField txtY;
	private JTextField txtRadius;
	private JTextField txtOuterColor;
	private JTextField txtInnerColor;

	private Color inColor = Color.WHITE;
	private Color outColor = Color.BLACK;

	private boolean ok = false;

	public DlgCircleInput() {
		setSize(450, 300);
		setModal(true);

		JPanel panel = new JPanel();
		setTitle("IT15-2022-Ksenija-Mudri");
		getContentPane().add(panel, BorderLayout.CENTER);
		GridBagLayout gbl_panel = new GridBagLayout();
		gbl_panel.columnWidths = new int[] { 0, 0, 0 };
		gbl_panel.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0 };
		gbl_panel.columnWeights = new double[] { 1.0, 1.0, Double.MIN_VALUE };
		gbl_panel.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		panel.setLayout(gbl_panel);

		JLabel lblRadius = new JLabel("Radius");
		GridBagConstraints gbc_lblRadius = new GridBagConstraints();
		gbc_lblRadius.anchor = GridBagConstraints.EAST;
		gbc_lblRadius.insets = new Insets(0, 0, 5, 5);
		gbc_lblRadius.gridx = 0;
		gbc_lblRadius.gridy = 2;
		panel.add(lblRadius, gbc_lblRadius);

		txtRadius = new JTextField();
		GridBagConstraints gbc_txtRadius = new GridBagConstraints();
		gbc_txtRadius.anchor = GridBagConstraints.WEST;
		gbc_txtRadius.insets = new Insets(0, 0, 5, 0);
		gbc_txtRadius.gridx = 1;
		gbc_txtRadius.gridy = 2;
		panel.add(txtRadius, gbc_txtRadius);
		txtRadius.setColumns(10);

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

		JButton btnOuterColor = new JButton("Line color");
		btnOuterColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color chosen = JColorChooser.showDialog(null, "Choose the outer color", outColor);
				if (chosen != null) {
					setOutColor(chosen);
				}
			}
		});
		GridBagConstraints gbc_btnOuterColor = new GridBagConstraints();
		gbc_btnOuterColor.anchor = GridBagConstraints.EAST;
		gbc_btnOuterColor.insets = new Insets(0, 0, 5, 5);
		gbc_btnOuterColor.gridx = 0;
		gbc_btnOuterColor.gridy = 3;
		panel.add(btnOuterColor, gbc_btnOuterColor);

		txtOuterColor = new JTextField();
		txtOuterColor.setEnabled(false);
		txtOuterColor.setText("Black");
		GridBagConstraints gbc_txtOuterColor = new GridBagConstraints();
		gbc_txtOuterColor.anchor = GridBagConstraints.WEST;
		gbc_txtOuterColor.insets = new Insets(0, 0, 5, 0);
		gbc_txtOuterColor.gridx = 1;
		gbc_txtOuterColor.gridy = 3;
		panel.add(txtOuterColor, gbc_txtOuterColor);
		txtOuterColor.setColumns(10);

		JButton btnInnerColor = new JButton("Area color");
		btnInnerColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color chosen = JColorChooser.showDialog(null, "Choose a Color", inColor);
				if (chosen != null) {
					setInColor(chosen);
				}
			}
		});
		GridBagConstraints gbc_btnInnerColor = new GridBagConstraints();
		gbc_btnInnerColor.anchor = GridBagConstraints.EAST;
		gbc_btnInnerColor.insets = new Insets(0, 0, 5, 5);
		gbc_btnInnerColor.gridx = 0;
		gbc_btnInnerColor.gridy = 4;
		panel.add(btnInnerColor, gbc_btnInnerColor);

		txtInnerColor = new JTextField();
		txtInnerColor.setEnabled(false);
		txtInnerColor.setText("White");
		GridBagConstraints gbc_txtInnerColor = new GridBagConstraints();
		gbc_txtInnerColor.anchor = GridBagConstraints.WEST;
		gbc_txtInnerColor.insets = new Insets(0, 0, 5, 0);
		gbc_txtInnerColor.gridx = 1;
		gbc_txtInnerColor.gridy = 4;
		panel.add(txtInnerColor, gbc_txtInnerColor);
		txtInnerColor.setColumns(10);

		GridBagConstraints gbc_btnOk = new GridBagConstraints();
		gbc_btnOk.anchor = GridBagConstraints.EAST;
		gbc_btnOk.insets = new Insets(0, 0, 0, 5);
		gbc_btnOk.gridx = 0;
		gbc_btnOk.gridy = 5;

		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setOk(false);
				setVisible(false);
			}
		});
		GridBagConstraints gbc_btnCancel = new GridBagConstraints();
		gbc_btnCancel.anchor = GridBagConstraints.WEST;
		gbc_btnCancel.gridx = 1;
		gbc_btnCancel.gridy = 5;
		panel.add(btnCancel, gbc_btnCancel);

		JButton btnOk = new JButton("OK");
		panel.add(btnOk, gbc_btnOk);
		btnOk.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if (txtX.getText().isEmpty() || txtY.getText().isEmpty() || txtRadius.getText().isEmpty())
						throw new IllegalArgumentException("All arguments must be entered");

					if (Integer.parseInt(txtX.getText()) < 0
							|| Integer.parseInt(txtY.getText()) < 0
							|| Integer.parseInt(txtRadius.getText()) < 0)
						throw new IllegalArgumentException("Invalid Argument");

					setP(new Point(Integer.parseInt(txtX.getText()), Integer.parseInt(txtY.getText()), outColor));
					setC(new Circle(p, Integer.parseInt(txtRadius.getText()), outColor, inColor));

					setOk(true);
					setVisible(false);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
	}

	public void setOutColor(Color outColor) {
		this.outColor = outColor;
		if (txtOuterColor != null) {
			txtOuterColor.setText(outColor.toString());
		}
	}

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

	public Circle getC() {
		return c;
	}

	public void setC(Circle c) {
		this.c = c;
		this.txtX.setText(Integer.toString(c.getCenter().getX()));
		this.txtY.setText(Integer.toString(c.getCenter().getY()));
		this.txtRadius.setText(Integer.toString(c.getRadius()));
		this.outColor = c.getOutColor();
		this.inColor = c.getInColor();

		txtOuterColor.setText(outColor.toString());
		txtInnerColor.setText(inColor.toString());
	}

	public JTextField getCoordX() {
		return txtX;
	}

	public JTextField getCoordY() {
		return txtY;
	}
}
