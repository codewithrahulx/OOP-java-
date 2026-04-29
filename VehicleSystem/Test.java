package VehicleSystem;

public class Test {

    public static void main(String[] args) {

        Vehicle v1 = new Car("Honda", 4);
        Vehicle v2 = new Car("Audi", 3);
        Vehicle v3 = new Car("Tesla", 4);

        v1.start();
        v2.stop();
        v3.start();
    }
}