package practicelab3;

public class Student {
	protected String name ;
	protected int rollno;
	
	Student(String name , int rollno){
		this.name = name ;
		this.rollno = rollno;
	}
	double calculatefee() {
		return 0;
	}
	void display() {
		System.out.println("Name :"+name +",Roll :"+rollno);
	}
	
}
