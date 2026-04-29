package practicelab1;

public class test {
	public static void main(String []  args) {
		Calculator c = new Calculator();
		System.out.println("sum of two nummber "+c.add(7, 9));
		System.out.println("sum of three nummber "+c.add(7, 9 , 10));
		System.out.println("sum of two nummber "+c.add(7.5, 9.5));
		System.out.println("sum of four nummber "+c.add(7, 9 , 10 , 2));
	}
}
