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

import adapter.HexagonAdapter;
import geometry.Point;

public class DlgHexagonInput extends JDialog {
	private JTextField txtX;
	private JTextField txtY;
	private JTextField txtRadius;
	private JButton btnInnerColor;
	private JButton btnOuterColor;

	private Color inColor = Color.white;
	private Color outColor = Color.black;
	private HexagonAdapter hexagonAdapter = null;
	private boolean ok;
	private JTextField txtOuterColor;
	private JTextField txtInnerColor;

	public void setP(Point p) {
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

	public HexagonAdapter getHexagonAdapter() {
		return hexagonAdapter;
	}

	public void setHexagonAdapter(HexagonAdapter hexagonAdapter) {
		this.txtX.setText(Integer.toString(hexagonAdapter.getHexagon().getX()));
		this.txtY.setText(Integer.toString(hexagonAdapter.getHexagon().getY()));
		this.txtRadius.setText(Integer.toString(hexagonAdapter.getHexagon().getR()));
		this.inColor = hexagonAdapter.getHexagon().getAreaColor();
		this.outColor = hexagonAdapter.getHexagon().getBorderColor();

		this.btnInnerColor.setBackground(inColor);
		this.btnOuterColor.setBackground(outColor);
		this.txtInnerColor.setText(inColor.toString());
		this.txtOuterColor.setText(outColor.toString());
	}

	public JTextField getCoordX() {
		return txtX;
	}

	public JTextField getCoordY() {
		return txtY;
	}

	public DlgHexagonInput() {
		setTitle("IT15-2022-Ksenija-Mudri");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setModal(true);
		JPanel panel = new JPanel();
		setSize(450, 300);
		getContentPane().add(panel, BorderLayout.CENTER);
		GridBagLayout gbl_panel = new GridBagLayout();
		gbl_panel.columnWidths = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		gbl_panel.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		gbl_panel.columnWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 1.0,
				Double.MIN_VALUE };
		gbl_panel.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		panel.setLayout(gbl_panel);

		JLabel lblX = new JLabel("X");
		GridBagConstraints gbc_lblX = new GridBagConstraints();
		gbc_lblX.insets = new Insets(0, 0, 5, 5);
		gbc_lblX.gridx = 4;
		gbc_lblX.gridy = 1;
		panel.add(lblX, gbc_lblX);

		txtX = new JTextField();
		GridBagConstraints gbc_txtX = new GridBagConstraints();
		gbc_txtX.insets = new Insets(0, 0, 5, 5);
		gbc_txtX.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtX.gridx = 8;
		gbc_txtX.gridy = 1;
		panel.add(txtX, gbc_txtX);
		txtX.setColumns(10);

		JLabel lblY = new JLabel("Y");
		GridBagConstraints gbc_lblY = new GridBagConstraints();
		gbc_lblY.insets = new Insets(0, 0, 5, 5);
		gbc_lblY.gridx = 4;
		gbc_lblY.gridy = 2;
		panel.add(lblY, gbc_lblY);

		txtY = new JTextField();
		GridBagConstraints gbc_txtY = new GridBagConstraints();
		gbc_txtY.insets = new Insets(0, 0, 5, 5);
		gbc_txtY.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtY.gridx = 8;
		gbc_txtY.gridy = 2;
		panel.add(txtY, gbc_txtY);
		txtY.setColumns(10);

		JLabel lblRadius = new JLabel("Radius");
		GridBagConstraints gbc_lblRadius = new GridBagConstraints();
		gbc_lblRadius.insets = new Insets(0, 0, 5, 5);
		gbc_lblRadius.gridx = 4;
		gbc_lblRadius.gridy = 3;
		panel.add(lblRadius, gbc_lblRadius);

		txtRadius = new JTextField();
		GridBagConstraints gbc_txtRadius = new GridBagConstraints();
		gbc_txtRadius.insets = new Insets(0, 0, 5, 5);
		gbc_txtRadius.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtRadius.gridx = 8;
		gbc_txtRadius.gridy = 3;
		panel.add(txtRadius, gbc_txtRadius);
		txtRadius.setColumns(10);

		btnOuterColor = new JButton("Line Color");
		btnOuterColor.addActionListener(event -> {
			outColor = JColorChooser.showDialog(null, "Choose outer color", outColor);
			if (outColor == null)
				outColor = Color.BLACK;
			btnOuterColor.setBackground(outColor);
			txtOuterColor.setText(outColor.toString());
		});
		btnOuterColor.setBackground(outColor);
		GridBagConstraints gbc_btnOuterColor = new GridBagConstraints();
		gbc_btnOuterColor.insets = new Insets(0, 0, 5, 5);
		gbc_btnOuterColor.gridx = 4;
		gbc_btnOuterColor.gridy = 4;
		panel.add(btnOuterColor, gbc_btnOuterColor);

		JButton btnOk = new JButton("Ok");
		btnOk.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if (txtX.getText().isEmpty() || txtY.getText().isEmpty() || txtRadius.getText().isEmpty())
						throw new IllegalArgumentException("All arguments must be entered");

					if (Integer.parseInt(txtX.getText()) < 0
							|| Integer.parseInt(txtY.getText()) < 0
							|| Integer.parseInt(txtRadius.getText()) < 0)
						throw new IllegalArgumentException("Invalid Argument");

					hexagonAdapter = new HexagonAdapter(
							new Point(Integer.parseInt(txtX.getText()), Integer.parseInt(txtY.getText())),
							Integer.parseInt(txtRadius.getText()), inColor, outColor);

					setOk(true);
					setVisible(false);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		btnInnerColor = new JButton("Area Color");
		btnInnerColor.addActionListener(event -> {
			inColor = JColorChooser.showDialog(null, "Choose inner color", inColor);
			if (inColor == null)
				inColor = Color.white;
			btnInnerColor.setBackground(inColor);
			txtInnerColor.setText(inColor.toString());
		});

		txtOuterColor = new JTextField(outColor.toString());
		txtOuterColor.setEnabled(false);
		GridBagConstraints gbc_txtOuterColor = new GridBagConstraints();
		gbc_txtOuterColor.insets = new Insets(0, 0, 5, 5);
		gbc_txtOuterColor.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtOuterColor.gridx = 8;
		gbc_txtOuterColor.gridy = 4;
		panel.add(txtOuterColor, gbc_txtOuterColor);
		txtOuterColor.setColumns(10);

		btnInnerColor.setBackground(inColor);
		GridBagConstraints gbc_btnInnerColor = new GridBagConstraints();
		gbc_btnInnerColor.insets = new Insets(0, 0, 5, 5);
		gbc_btnInnerColor.gridx = 4;
		gbc_btnInnerColor.gridy = 5;
		panel.add(btnInnerColor, gbc_btnInnerColor);

		txtInnerColor = new JTextField(inColor.toString());
		txtInnerColor.setEnabled(false);
		GridBagConstraints gbc_txtInnerColor = new GridBagConstraints();
		gbc_txtInnerColor.insets = new Insets(0, 0, 5, 5);
		gbc_txtInnerColor.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtInnerColor.gridx = 8;
		gbc_txtInnerColor.gridy = 5;
		panel.add(txtInnerColor, gbc_txtInnerColor);
		txtInnerColor.setColumns(10);

		GridBagConstraints gbc_btnOk = new GridBagConstraints();
		gbc_btnOk.anchor = GridBagConstraints.NORTH;
		gbc_btnOk.insets = new Insets(0, 0, 0, 5);
		gbc_btnOk.gridx = 8;
		gbc_btnOk.gridy = 8;
		panel.add(btnOk, gbc_btnOk);

		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setOk(false);
				setVisible(false);
			}
		});
		GridBagConstraints gbc_btnCancel = new GridBagConstraints();
		gbc_btnCancel.insets = new Insets(0, 0, 0, 5);
		gbc_btnCancel.gridx = 11;
		gbc_btnCancel.gridy = 8;
		panel.add(btnCancel, gbc_btnCancel);
	}
}
