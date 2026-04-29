package practicelab3;

public class test {
	public static void main(String []  args ) {
		try {
			Student s1 = new Undergraduate("rahul " , 101 , 20 , 2000);
			Student s2 = new Graduate("puja", 102 , "AI research ", 15000);
			s1.display();
			System.out.println();
			s2.display();
		}catch(IllegalArgumentException e ) {
			System.out.println("Eroor" +e.getMessage());
		}
	}
}
