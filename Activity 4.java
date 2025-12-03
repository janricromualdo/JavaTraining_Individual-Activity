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
		// TODO Auto-generated method stub
	//* activity 4
		Scanner askAge = new Scanner(System.in);
		System.out.println("Enter your Age: ");
		int ageGet = askAge.nextInt();
		
		if (ageGet < 18) {
			System.out.println("Minor");
		}
		else if(ageGet >= 18 && ageGet <= 59 ) {
			System.out.println("Adult");
		}
		else if(ageGet >= 60 ) {
			System.out.println("Senior");
		}
		
	}

}