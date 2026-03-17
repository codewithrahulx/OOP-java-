package classmethod;

public class Teacher {
	String name , gender;
	int phone;

	void setinformation( String n , String g,int p) {
		name=n;
		gender=g;
		phone=p;
		
	}
	
	void displayinformation() {
		System.out.println("Name :" + name);
		System.out.println("Gender :" +gender);
		System.out.println("Name :" + phone);
	}
}
 