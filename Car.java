/**
 * 
 */
package ph.com.bpi.dec09.exec2;

/**
 * 
 */
public class Car extends Vehicle implements Refuelable{
	
	public Car(int numberofWheels, String brand){
		super(numberofWheels,brand);
	}
	@Override
	void startEngine(){
		System.out.println("Car is starting....");
	}
	
	@Override
	public void refuel() {
		System.out.println("Car is refueling....");
	}


}
