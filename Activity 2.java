package ph.com.bpi.dec01;
import java.util.Scanner;

/**
 * 
 */
public class Day1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		Scanner askAge = new Scanner(System.in);
		System.out.println("what is your Age: ");
		String ageGet = askAge.nextLine();
		
		int intAge = Integer.parseInt(ageGet);
		double doubleAge = (double) intAge;
		
		System.out.println("Your Age as INT: " + intAge);
		System.out.println("Your Age as DOUBLE: " + doubleAge);
		
		
	}

}