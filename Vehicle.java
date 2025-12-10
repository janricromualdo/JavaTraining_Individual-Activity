/**
 * 
 */
package ph.com.bpi.dec09.exec2;

/**
 * 
 */
public abstract class Vehicle {
	private int numberofWheels;
	private String brand;
	
	public Vehicle(int numberofWheels, String brand) {
		this.numberofWheels = numberofWheels;
		this.brand = brand;
	}
	
	void setBrand(String brand) {
		this.brand = brand;
	}
	
	String getBrand() {
		return this.brand;
	}
	void setnumberofWheels(int numberofWheels) {
		this.numberofWheels = numberofWheels;
	}
	
	int getnumberofWheels() {
		return this.numberofWheels;
	}
	
	abstract void startEngine();
	abstract void refuel();
	
	void destroy() {
		System.out.println("Vehicle " + this.brand + " has been destroyed!!");
	}

}
