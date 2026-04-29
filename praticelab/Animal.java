package praticelab;

public class Animal {
	protected String name ;
	protected int age ;
	
	public Animal(String name , int age) {
		 this.name = name ;
		 this.age = age ;
	 }
	public void makesound() {
		System.out.println("some generic Animal sound");
	}
	public void display() {
		System.out.println("Name" + name +",age" + age);
	}
}
 