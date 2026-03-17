package static_block;

public class staticblock {
	static 	String name ;
	static int id ;
	static {
		name ="Rahul";
		id = 123;
	}
	 static void display() {
		System.out.println("Name :" +name );
		System.out.println("ID :" +id);
	}
}
