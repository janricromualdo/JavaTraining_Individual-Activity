package ph.com.bpi.dec09;

public class MSWord extends Program{
	
	String setname;
	
	public MSWord(String name) {
		this.setName(name);
	}
	
	@Override
	public void run() {
		System.out.println("Opening MS Word...");
		setisRunning(true);
		
	}
	
	@Override
	public void stop() {
		System.out.println("Stopping MS Word...");
		setisRunning(false);
	}
}
