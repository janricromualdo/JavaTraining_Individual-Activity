/**
 * 
 */
package ph.com.bpi.dec04;

/**
 * 
 */
public class Exercise1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car mycar = new Car();
		mycar.brand = "Nothing";
		mycar.color = "white";
		mycar.mileage = 0;
		mycar.speak();
		mycar.run(mycar.mileage);
		
		Car dreamcar = new Car("Ferrari","Red",2500);
		dreamcar.speak();
		dreamcar.run(dreamcar.mileage);

	}

}
