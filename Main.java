/**
 * 
 */
package ph.com.bpi.dec09.exec2;

/**
 * 
 */
public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle car = new Car(4,"Honda");
		Vehicle truck = new Truck(16,"Isuzu");
		
		refuelVehicle(car);
		startVehicle(car);
		destroyVehicle(car);
		
		refuelVehicle(truck);
		startVehicle(truck);
		destroyVehicle(truck);
		
	}
	public static void destroyVehicle(Vehicle vbrand) {
		vbrand.destroy();
	}
	
	public static void refuelVehicle(Vehicle vbrand) {
		vbrand.refuel();
		System.out.println("Vehicle " + vbrand.getnumberofWheels() + " wheels " + vbrand.getBrand() + " is now full tank");
	}
	
	public static void startVehicle(Vehicle vbrand) {
		vbrand.startEngine();
		System.out.println("Vehicle " + vbrand.getBrand() + " is now running 300kph");
	}
	

}
