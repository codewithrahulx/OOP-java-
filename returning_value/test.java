package returning_value;

public class test {
	public static void main (String []  args) {
		returningvaluedemo obj1 = new returningvaluedemo();
		int result = obj1.square(5);
		System.out.print("the result is :" + result);
		System.out.println("\n");
		
		returningvaluedemo obj2= new returningvaluedemo();
		int result1 = obj2.square(10);
		System.out.print("the result is :" + result1);
	}
}
