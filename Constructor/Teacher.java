package Constructor;

public class Teacher {
	String name, gender;
	int phone;
	Teacher(String n , String g , int ph){
		name=n;
		gender=g;
		phone=ph;
	}
	void displayinformation() {
		System.out.println("Name :" +name);
		System.out.println("Gender :" +gender);
		System.out.println("Name :" +phone);
		System.out.println("\n");
	}
}