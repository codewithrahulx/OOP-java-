package Inheritance;

public class Teacher extends person {
	// name , age invisible  because i extends person class
	
	String qualification;
	
	void displayinformation2() {
		//System.out.println("Name :" +name);
		//System.out.println("Age :" +age);
		displayinformation1();
		System.out.println("Qualification :" +qualification);
	}
	

}
