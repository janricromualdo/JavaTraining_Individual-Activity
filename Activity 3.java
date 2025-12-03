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
		
		Scanner input = new Scanner(System.in);
		System.out.print("Enter first integer: ");
		int getInt1 = input.nextInt();
		
		System.out.print("Enter second integer: ");
		int getInt2 = input.nextInt();
		
		int sum = getInt1 + getInt2;
		System.out.println("Sum: " + sum);
		
        int difference = getInt1 - getInt2;
        System.out.println("Difference: " + difference);
        
        int product = getInt1 * getInt2;
        System.out.println("Product: " + product);
        
        input.close();
	}
}