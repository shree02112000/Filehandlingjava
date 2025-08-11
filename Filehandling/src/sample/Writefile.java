package sample;

import java.io.FileWriter;
import java.io.IOException;

public class Writefile {

	public static void main(String[] args) {
		try {
			FileWriter myobj = new FileWriter("C:\\Users\\shree\\Desktop\\sample\\simple.txt");
			myobj.write("this is my java file");
			myobj.close();
			
		}catch(IOException e) {
			System.out.println("an error occured");
			
		}
	}
}
