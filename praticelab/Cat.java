package praticelab;

public class Cat extends Animal{
	public Cat(String name , int age) {
		super(name ,age );
		System.out.println("Cat constructor called");
	}
	public void makesound() {
		System.out.println(name +"says meow meow");
	}
	
}
