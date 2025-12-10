/**
 * 
 */
package ph.com.bpi.dec09.exec2;

/**
 * 
 */
public class Truck extends Vehicle implements Refuelable{
	int numberofWheels;
	String brand;
	
	public Truck(int numberofWheels, String brand){
		super(numberofWheels,brand);
	}
	@Override
	void startEngine(){
		System.out.println("Truck is starting....");
	}
	
	@Override
	public void refuel() {
		System.out.println("Truck is refueling....");

	}
	
	
}
