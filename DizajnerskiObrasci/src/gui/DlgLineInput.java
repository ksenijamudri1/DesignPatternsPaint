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
import javax.swing.SwingConstants;

import geometry.Line;
import geometry.Point;

public class DlgLineInput extends JDialog {
	private JTextField txtX;
	private JTextField txtY;
	private Color outColor = Color.BLACK;
	private Point p;
	private Point p2;
	private Line l;
	private boolean ok = false;
	private JTextField txtX2;
	private JTextField txtY2;
	private JTextField txtOuterColor;

	public void setP(Point p) {
		this.p = p;
		this.txtX.setText(Integer.toString(p.getX()));
		this.txtY.setText(Integer.toString(p.getY()));
		this.outColor = p.getOutColor();
		txtOuterColor.setText(outColor.toString());
	}

	public boolean isOk() {
		return ok;
	}

	public void setOk(boolean ok) {
		this.ok = ok;
	}

	public void setP2(Point p2) {
		this.p2 = p2;
		this.txtX2.setText(Integer.toString(p2.getX()));
		this.txtY2.setText(Integer.toString(p2.getY()));
	}

	public Line getL() {
		return l;
	}

	public void setL(Line l) {
		this.l = l;
	}

	public JTextField getCoordX() {
		return txtX;
	}

	public JTextField getCoordY() {
		return txtY;
	}

	public JTextField getCoordX2() {
		return txtX2;
	}

	public JTextField getCoordY2() {
		return txtY2;
	}

	public Color getOutColor() {
		return outColor;
	}

	public void setOutColor(Color outColor) {
		this.outColor = outColor;
		if (txtOuterColor != null) {
			txtOuterColor.setText(outColor.toString());
		}
	}

	public DlgLineInput() {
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
					if (txtX.getText().isEmpty() || txtY.getText().isEmpty() || txtX2.getText().isEmpty()
							|| txtY2.getText().isEmpty())
						throw new IllegalArgumentException("All arguments must be entered");

					if (Integer.parseInt(txtX.getText()) < 0 || Integer.parseInt(txtY.getText()) < 0
							|| Integer.parseInt(txtX2.getText()) < 0 || Integer.parseInt(txtY2.getText()) < 0)
						throw new IllegalArgumentException("Invalid Argument");

					setP(new Point(Integer.parseInt(txtX.getText()), Integer.parseInt(txtY.getText()), outColor));
					setP2(new Point(Integer.parseInt(txtX2.getText()), Integer.parseInt(txtY2.getText()), outColor));
					setL(new Line(p, p2, outColor));
					l.setOutColor(getOutColor());

					setOk(true);
					setVisible(false);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		JLabel lblX2 = new JLabel("X2");
		GridBagConstraints gbc_lblX2 = new GridBagConstraints();
		gbc_lblX2.insets = new Insets(0, 0, 5, 5);
		gbc_lblX2.anchor = GridBagConstraints.EAST;
		gbc_lblX2.gridx = 0;
		gbc_lblX2.gridy = 3;
		panel.add(lblX2, gbc_lblX2);

		txtX2 = new JTextField();
		GridBagConstraints gbc_txtX2 = new GridBagConstraints();
		gbc_txtX2.anchor = GridBagConstraints.WEST;
		gbc_txtX2.insets = new Insets(0, 0, 5, 0);
		gbc_txtX2.gridx = 1;
		gbc_txtX2.gridy = 3;
		panel.add(txtX2, gbc_txtX2);
		txtX2.setColumns(10);

		JLabel lblY2 = new JLabel("Y2");
		GridBagConstraints gbc_lblY2 = new GridBagConstraints();
		gbc_lblY2.insets = new Insets(0, 0, 5, 5);
		gbc_lblY2.anchor = GridBagConstraints.EAST;
		gbc_lblY2.gridx = 0;
		gbc_lblY2.gridy = 4;
		panel.add(lblY2, gbc_lblY2);

		txtY2 = new JTextField();
		GridBagConstraints gbc_txtY2 = new GridBagConstraints();
		gbc_txtY2.anchor = GridBagConstraints.WEST;
		gbc_txtY2.insets = new Insets(0, 0, 5, 0);
		gbc_txtY2.gridx = 1;
		gbc_txtY2.gridy = 4;
		panel.add(txtY2, gbc_txtY2);
		txtY2.setColumns(10);

		JButton btnOuterColor = new JButton("Color");
		btnOuterColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color chosen = JColorChooser.showDialog(null, "Choose a color", outColor);
				if (chosen != null) {
					setOutColor(chosen);
				}
			}
		});
		GridBagConstraints gbc_btnOuterColor = new GridBagConstraints();
		gbc_btnOuterColor.anchor = GridBagConstraints.EAST;
		gbc_btnOuterColor.insets = new Insets(0, 0, 5, 5);
		gbc_btnOuterColor.gridx = 0;
		gbc_btnOuterColor.gridy = 5;
		panel.add(btnOuterColor, gbc_btnOuterColor);

		txtOuterColor = new JTextField();
		txtOuterColor.setHorizontalAlignment(SwingConstants.CENTER);
		txtOuterColor.setEnabled(false);
		GridBagConstraints gbc_txtOuterColor = new GridBagConstraints();
		gbc_txtOuterColor.anchor = GridBagConstraints.WEST;
		gbc_txtOuterColor.insets = new Insets(0, 0, 5, 0);
		gbc_txtOuterColor.gridx = 1;
		gbc_txtOuterColor.gridy = 5;
		panel.add(txtOuterColor, gbc_txtOuterColor);
		txtOuterColor.setColumns(10);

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
