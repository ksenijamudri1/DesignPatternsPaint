package strategy;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import geometry.Shape;
import model.DrawingModel;

/** Saves and opens the complete drawing using Java serialization. */
public class FileSerialization implements Strategy {
	private DrawingModel model;

	public FileSerialization(DrawingModel model) {
		this.model = model;
	}

	@Override
	public void saveFile(File file) {
		try {
			String path = file.getAbsolutePath();
			if (!path.toLowerCase().endsWith(".txt")) {
				path += ".txt";
			}
			FileOutputStream fileOutputStream = new FileOutputStream(path);
			ObjectOutputStream outputObjStream = new ObjectOutputStream(fileOutputStream);
			outputObjStream.writeObject(model.getListOfShapes());
			outputObjStream.close();
			fileOutputStream.close();
		} catch (Exception exception) {
			System.out.println(exception.getMessage());
		}
	}

	@Override
	public void openFile(File file) {
		try {
			FileInputStream fileInputStream = new FileInputStream(file);
			ObjectInputStream inputObjStream = new ObjectInputStream(fileInputStream);
			ArrayList<Shape> listOfShapes = (ArrayList<Shape>) inputObjStream.readObject();
			model.addAllShapes(listOfShapes);
			inputObjStream.close();
			fileInputStream.close();
		} catch (Exception exception) {
			System.out.println(exception.getMessage());
		}
	}
}
