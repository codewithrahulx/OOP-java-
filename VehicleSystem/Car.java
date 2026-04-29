package VehicleSystem;

public class Car extends Vehicle {
	private int doors ;
	public Car (String Brand , int doors) {
		super(Brand);
		this.doors = doors;
	}
	public void start() {
		System.out.println(Brand +"Car" + doors + "doors is starting Vroom");
	}
	public void stop () {
		System.out.println(Brand+"Car is stopping.Brakes applied");
	}
}
