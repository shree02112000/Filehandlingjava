package sample;
import java.io.File;

public class Createfile {

	public static void main(String[] args) {
	try {
		
	File obj = new File("C:\\Users\\shree\\Desktop\\sample\\simple.txt");
	
	if(obj.createNewFile()) {
		System.out.println("file was created");
	}else {
		System.out.println("error occured");
	}
	
	}catch(Exception e) {
		System.out.println("an error occured");
	}
	}
}
