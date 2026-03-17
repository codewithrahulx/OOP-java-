package constructoroverloading;

public class test {
	public static void main(String[]  args) {
		Teacher  teacher1 = new Teacher ("rahul" , "male", 012345);
		teacher1.displayinformation();
		
		Teacher teacher2 = new Teacher ("puja" , "female", 01234);
		teacher2.displayinformation();
		
		 Teacher teacher3 = new Teacher();
		 teacher3.displayinformation();
	}
}
