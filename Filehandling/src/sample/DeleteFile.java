package sample;
import java.io.File;


public class DeleteFile {
public static void main(String[] args) {
	File myobj = new File("C:\\Users\\shree\\Desktop\\sample\\simple.txt");
	if(myobj.delete()) {
		System.out.println("file deleted");
	}else {
		System.out.println("error");
	}
}
}
