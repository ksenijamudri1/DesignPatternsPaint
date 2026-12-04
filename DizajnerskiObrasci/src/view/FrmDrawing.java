package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JToggleButton;
import javax.swing.ListModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileFilter;
import javax.swing.filechooser.FileNameExtensionFilter;

import controller.DrawingController;
import gui.PnlDrawing;
import model.DrawingModel;
import observer.Observer;

public class FrmDrawing extends JFrame implements Observer {

	private JPanel contentPane;
	private ButtonGroup buttonGroup = new ButtonGroup();
	private Color activeOuterColor = Color.black;
	private Color activeInnerColor = Color.white;
	private DrawingController controller;
	private PnlDrawing view = new PnlDrawing();
	private DrawingModel model;
	private final int opDrawing = 1;
	private final int opEdDel = 0;
	private FileNameExtensionFilter drawingFilter = new FileNameExtensionFilter("Drawing", "txt");
	private FileNameExtensionFilter logFilter = new FileNameExtensionFilter("Log", "txt");
	private JButton btnFrmOuterColor;
	private JButton btnFrmInnerColor;
	private JToggleButton tglbtnLine;
	private JToggleButton tglbtnCircle;
	private JToggleButton tglbtnDonut;
	private JToggleButton tglbtnHexagon;
	private JToggleButton tglbtnPoint;
	private JToggleButton tglbtnRectangle;
	private JToggleButton tglbtnSelect;
	private JButton btnBringToFront;
	private JButton btnBringToBack;
	private JButton btnToFront;
	private JButton btnToBack;
	private JButton btnModify;
	private JButton btnSave;
	private JButton btnOpen;
	private JButton btnRedo;
	private JButton btnLoad;
	private JButton btnLoadOne;
	private JButton btnDelete;
	private JButton btnUndo;
	private ListModel<String> listModel;

	private JFileChooser saveFileChooser;
	private JFileChooser openFileChooser;

	public JFileChooser getSaveFileChooser() {
		return saveFileChooser;
	}

	public JFileChooser getOpenFileChooser() {
		return openFileChooser;
	}

	public PnlDrawing getView() {
		return view;
	}

	public FileFilter getLogFilter() {
		return logFilter;
	}

	public DefaultListModel<String> getDefaultListLogModel() {
		return (DefaultListModel<String>) this.listModel;
	}

	public FrmDrawing(DrawingController dc, DrawingModel dm, ListModel<String> listModel) {
		this.listModel = listModel;
		model = dm;
		controller = dc;

		setSize(1000, 500);
		setLocationRelativeTo(null);
		setTitle("IT15-2022-Ksenija-Mudri");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel pnlDrawAndSelect = new JPanel();
		pnlDrawAndSelect.setBorder(
				new TitledBorder(null, "Draw and Select", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		contentPane.add(pnlDrawAndSelect, BorderLayout.NORTH);

		tglbtnCircle = new JToggleButton("Circle");
		tglbtnCircle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tglbtnCircle.setSelected(true);
				controller.setCurrentState(opDrawing);
			}
		});
		buttonGroup.add(tglbtnCircle);
		pnlDrawAndSelect.add(tglbtnCircle);

		tglbtnDonut = new JToggleButton("Donut");
		tglbtnDonut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tglbtnDonut.setSelected(true);
				controller.setCurrentState(opDrawing);
			}
		});
		buttonGroup.add(tglbtnDonut);
		pnlDrawAndSelect.add(tglbtnDonut);

		tglbtnHexagon = new JToggleButton("Hexagon");
		tglbtnHexagon.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tglbtnHexagon.setSelected(true);
				controller.setCurrentState(opDrawing);
			}
		});
		buttonGroup.add(tglbtnHexagon);
		pnlDrawAndSelect.add(tglbtnHexagon);

		tglbtnLine = new JToggleButton("Line");
		tglbtnLine.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tglbtnLine.setSelected(true);
				controller.setCurrentState(opDrawing);
			}
		});
		buttonGroup.add(tglbtnLine);
		pnlDrawAndSelect.add(tglbtnLine);

		tglbtnPoint = new JToggleButton("Point");
		tglbtnPoint.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tglbtnPoint.setSelected(true);
				controller.setCurrentState(opDrawing);
			}
		});
		buttonGroup.add(tglbtnPoint);
		pnlDrawAndSelect.add(tglbtnPoint);

		tglbtnRectangle = new JToggleButton("Rectangle");
		tglbtnRectangle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tglbtnRectangle.setSelected(true);
				controller.setCurrentState(opDrawing);
			}
		});
		buttonGroup.add(tglbtnRectangle);
		pnlDrawAndSelect.add(tglbtnRectangle);

		tglbtnSelect = new JToggleButton("Select");
		pnlDrawAndSelect.add(tglbtnSelect);
		tglbtnSelect.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tglbtnSelect.setSelected(true);
				controller.setCurrentState(opEdDel);
			}
		});
		buttonGroup.add(tglbtnSelect);

		JPanel pnlActiveColors = new JPanel();
		pnlActiveColors
				.setBorder(new TitledBorder(null, "Active Colors", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		pnlDrawAndSelect.add(pnlActiveColors);

		btnFrmOuterColor = new JButton();
		btnFrmOuterColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color chosen = JColorChooser.showDialog(null, "Choose outer color", activeOuterColor);
				if (chosen != null) {
					activeOuterColor = chosen;
					controller.setActiveOuterColor(chosen);
					btnFrmOuterColor.setBackground(chosen);
				}
			}
		});
		btnFrmOuterColor.setBackground(activeOuterColor);
		btnFrmOuterColor.setOpaque(true);
		btnFrmOuterColor.setBorderPainted(false);
		pnlActiveColors.add(new JLabel("Outer Color"));
		pnlActiveColors.add(btnFrmOuterColor);

		btnFrmInnerColor = new JButton();
		btnFrmInnerColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color chosen = JColorChooser.showDialog(null, "Choose inner color", activeInnerColor);
				if (chosen != null) {
					activeInnerColor = chosen;
					controller.setActiveInnerColor(chosen);
					btnFrmInnerColor.setBackground(chosen);
				}
			}
		});
		btnFrmInnerColor.setBackground(activeInnerColor);
		btnFrmInnerColor.setOpaque(true);
		btnFrmInnerColor.setBorderPainted(false);
		pnlActiveColors.add(new JLabel("Inner Color"));
		pnlActiveColors.add(btnFrmInnerColor);

		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.CENTER);

		view.setList(controller.getModel().getListOfShapes());

		view.addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
				String s = "";

				if (tglbtnPoint.isSelected()) {
					s = "point";
				}
				if (tglbtnLine.isSelected()) {
					s = "line";
				}
				if (tglbtnCircle.isSelected()) {
					s = "circle";
				}
				if (tglbtnRectangle.isSelected()) {
					s = "rectangle";
				}
				if (tglbtnDonut.isSelected()) {
					s = "donut";
				}
				if (tglbtnHexagon.isSelected()) {
					s = "hexagon";
				}
				if (tglbtnSelect.isSelected()) {
					s = "select";
				}

				controller.draw(e, s);

				view.repaint();
				contentPane.repaint();
			}
		});
		panel.setLayout(new BorderLayout(0, 0));

		view.setBorder(new LineBorder(new Color(0, 0, 0), 3));
		view.setBackground(new Color(255, 255, 255));

		panel.add(view);

		JPanel pnlOperations = new JPanel();
		pnlOperations
				.setBorder(new TitledBorder(null, "Operations", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		contentPane.add(pnlOperations, BorderLayout.SOUTH);

		btnBringToFront = new JButton("Bring To Front");
		btnBringToFront.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.bringToFront();
				view.repaint();
				contentPane.repaint();
			}
		});
		pnlOperations.add(btnBringToFront);

		btnBringToBack = new JButton("Bring To Back");
		btnBringToBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.bringToBack();
				view.repaint();
				contentPane.repaint();
			}
		});
		pnlOperations.add(btnBringToBack);

		btnToFront = new JButton("To Front");
		btnToFront.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.toFront();
				view.repaint();
				contentPane.repaint();
			}
		});
		pnlOperations.add(btnToFront);

		btnToBack = new JButton("To Back");
		btnToBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.toBack();
				view.repaint();
				contentPane.repaint();
			}
		});
		pnlOperations.add(btnToBack);

		btnModify = new JButton("Modify");
		btnModify.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.modify();
				view.repaint();
				contentPane.repaint();
			}
		});
		pnlOperations.add(btnModify);

		btnDelete = new JButton("Delete");
		pnlOperations.add(btnDelete);
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.delete();
				view.repaint();
				contentPane.repaint();
			}
		});

		btnRedo = new JButton("Redo");
		btnRedo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.redoCommand();
				view.repaint();
				contentPane.repaint();
			}
		});

		btnUndo = new JButton("Undo");
		btnUndo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.undoCommand();
				view.repaint();
				contentPane.repaint();
			}
		});
		pnlOperations.add(btnUndo);
		pnlOperations.add(btnRedo);

		btnSave = new JButton("Save");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				saveFileChooser = new JFileChooser();
				saveFileChooser.addChoosableFileFilter(drawingFilter);
				saveFileChooser.addChoosableFileFilter(logFilter);
				saveFileChooser.setFileFilter(drawingFilter);
				controller.saveFile();
			}
		});
		pnlOperations.add(btnSave);

		btnOpen = new JButton("Open");
		btnOpen.addActionListener(actionEvent -> {
			openFileChooser = new JFileChooser();
			openFileChooser.addChoosableFileFilter(drawingFilter);
			openFileChooser.addChoosableFileFilter(logFilter);
			openFileChooser.setFileFilter(drawingFilter);
			controller.openFile();
		});
		pnlOperations.add(btnOpen);

		btnLoad = new JButton("Load");
		btnLoad.setEnabled(true);
		btnLoad.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.readCommand();
			}
		});
		pnlOperations.add(btnLoad);

		btnLoadOne = new JButton("Load One");
		btnLoadOne.setEnabled(true);
		btnLoadOne.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.readOneCommand();
			}
		});
		pnlOperations.add(btnLoadOne);

		JPanel pnlLog = new JPanel();
		pnlLog.setBorder(new TitledBorder(null, "Log", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		contentPane.add(pnlLog, BorderLayout.EAST);

		JList<String> list = new JList<String>(listModel);
		list.setAutoscrolls(true);
		JScrollPane scrollPane = new JScrollPane(list);
		scrollPane.setBounds(10, 11, 316, 472);

		pnlLog.add(scrollPane);
	}

	@Override
	public void update(int currentState, int numberOfSelectedShapes, int numberOfShapes, int numberOfUnexecutedCmd,
			int numberOfExecutedCmd, int numberOfLogs, String typeOfFile) {

		btnUndo.setEnabled(numberOfExecutedCmd != 0);
		btnRedo.setEnabled(numberOfUnexecutedCmd != 0);

		if (numberOfSelectedShapes == 0) {
			btnToFront.setEnabled(false);
			btnToBack.setEnabled(false);
			btnBringToFront.setEnabled(false);
			btnBringToBack.setEnabled(false);
		}

		btnSave.setEnabled(!(numberOfLogs == 0 && numberOfShapes == 0));
		btnLoad.setEnabled(true);
		btnLoadOne.setEnabled(true);

		if (opDrawing == currentState) {
			btnModify.setEnabled(false);
			btnDelete.setEnabled(false);
			btnBringToBack.setEnabled(false);
			btnBringToFront.setEnabled(false);
			btnToBack.setEnabled(false);
			btnToFront.setEnabled(false);

			btnFrmOuterColor.setEnabled(true);
			btnFrmInnerColor.setEnabled(true);
		}

		if (opEdDel == currentState) {
			if (numberOfSelectedShapes > 1) {
				btnModify.setEnabled(false);
				btnBringToBack.setEnabled(false);
				btnBringToFront.setEnabled(false);
				btnToBack.setEnabled(false);
				btnToFront.setEnabled(false);
			} else if (numberOfSelectedShapes == 1) {
				btnModify.setEnabled(true);
				ArrayList<Integer> selectedIndexes = model.getSelectedIndexes();
				if (!selectedIndexes.isEmpty()) {
					int index = selectedIndexes.get(0);
					int size = model.getListOfShapes().size();
					btnBringToFront.setEnabled(index != 0);
					btnToFront.setEnabled(index != 0);
					btnBringToBack.setEnabled(index != size - 1);
					btnToBack.setEnabled(index != size - 1);
				} else {
					btnBringToBack.setEnabled(false);
					btnBringToFront.setEnabled(false);
					btnToBack.setEnabled(false);
					btnToFront.setEnabled(false);
				}
			} else {
				btnModify.setEnabled(false);
				btnBringToBack.setEnabled(false);
				btnBringToFront.setEnabled(false);
				btnToBack.setEnabled(false);
				btnToFront.setEnabled(false);
			}

			btnDelete.setEnabled(numberOfSelectedShapes >= 1);

			btnFrmOuterColor.setEnabled(false);
			btnFrmInnerColor.setEnabled(false);
		}
	}
}
