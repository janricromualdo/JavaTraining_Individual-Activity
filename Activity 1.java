package ph.com.bpi.hello;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner askname = new Scanner(System.in);
		System.out.println("what is your name:");
		String nameString = askname.nextLine();
		System.out.println("Hello, " + nameString + "!");
	}

}