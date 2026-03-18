package methodoverriding;

public class test {
	public static void main(String [] args ) {
		teacher t1 = new teacher();
		t1.name="Rahul";
		t1.age=29;
		t1.qualification="Bsc in CSE";
		
		t1.displayinformation();
		
		person p1 = new person();
		p1.name="Sabyasachi das chowdhury";
		p1.age=30;
		
		
		p1.displayinformation();
	}
}
