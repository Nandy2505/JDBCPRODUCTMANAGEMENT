package sample;

import java.io.File;

public class data {
public static void main(String[] args) {
	try {
		File obj = new File("C:\\Users\\Nandhini\\OneDrive\\Desktop\\New folder\\sample.txt");
		obj.createNewFile();
	}catch(Exception e) {
		e.printStackTrace();
	}
}
}
