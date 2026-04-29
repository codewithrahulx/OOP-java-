package VehicleSystem;

public class Vehicle {
	protected String  Brand ;
	
	Vehicle(String Brand){
		this.Brand = Brand ;
	}
	public void start() {
		System.out.println(Brand +"Vehicle Starting....");
	}
	public void stop() {
		System.out.print(Brand +"Vechicle is Stopping...");
	}
}
