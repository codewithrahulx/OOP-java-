package Static_keyword;

public class Student {
	String name ;
	int id;
	static String universityname="LU";
	
	Student(String n , int i){
		name = n ;
		id=i ;
	}
	void displayinformation() {
		System.out.println("Name :"+name);
		System.out.println("Id :"+id);
		System.out.println("University Name :"+universityname);
		System.out.println("\n");
	}
}
