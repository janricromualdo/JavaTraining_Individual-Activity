package ph.com.bpi.dec09;

public abstract class Program {
	
	private String name;
	private boolean isRunning = false;
	
	public Program() {
		
	}
	
	public Program(String name) {
		this.name = name;
	}
	
	abstract void run();
	abstract void stop();
   
	public void setName(String name) {
		this.name = name;
	}
    String getName() {
	   return name;
   }
   
    void setisRunning(boolean isRunning) {
	   this.isRunning = isRunning;
   }
    boolean getIsRunning() {
	   return isRunning;
   }
   
	
	
	
}
