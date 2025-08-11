package sample;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Readfile {
public static void main(String[] args) {
	try {
		File myobj = new File("C:\\Users\\shree\\Desktop\\sample\\simple.txt");
		Scanner myreader = new Scanner(myobj);
		while(myreader.hasNextLine()){
			String data = myreader.nextLine();
	System.out.println(data);
		}
	}catch(FileNotFoundException e) {
		e.printStackTrace();
	}
}
}
