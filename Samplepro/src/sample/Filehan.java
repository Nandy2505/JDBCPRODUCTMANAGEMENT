package sample;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Filehan {
	public static void main(String[] args) {
		try {
			FileWriter myobj = new FileWriter("C:\\Users\\Nandhini\\OneDrive\\Desktop\\New folder\\");
			Scanner myreader = new Scanner(myobj);
			while(myreader.hasNextLine()) {
				String data = myreader.nextLine();
				System.out.println(data);
			}}
			catch(FileNotFoundException e) {
				e.printStackTrace();
			}
		}
	}


