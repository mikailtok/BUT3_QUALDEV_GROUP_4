package start;

import dao.FileReader;

import java.io.FileNotFoundException;

public class ReadFile {

	public static void main(String[] args) {
		FileReader reader = new FileReader();
		try {
			System.out.println(reader.read());
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}
}
