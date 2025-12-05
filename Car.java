/**
 * 
 */
package ph.com.bpi.dec04;

/**
 * 
 */
public class Car{
	String color;
	String brand;
	int mileage;
	int newmileage;
	void speak() {
		System.out.println("Hi! I am a " + brand + " car with a total mileage of " + mileage);
	}
	
	void run(int mileage) {
		System.out.println("My current ODO meter reading is " + mileage);
		this.newmileage = mileage + 500;
		System.out.println("After run my new ODO meter reading is " + newmileage);
		
	}
	
	public Car(String brand, String color, int mileage) {
		this.color = color;
		this.brand = brand;
		this.mileage = mileage;
	}
	public Car() {
		this.color = "";
		this.brand = "";
		this.mileage = 0;
	}
	
}
