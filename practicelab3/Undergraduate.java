package practicelab3;

public class Undergraduate extends Student {
	private int credits ;
	private int percreditfee;
	Undergraduate(String name , int rollno , int credits , int percreditfee ){
		super(name , rollno);
		this.percreditfee = percreditfee;
	}
	public double calculatefee() {
		return credits * percreditfee ;
		
	}
	void display() {
		super.display();
		System.out.println("Student type : Undergraduate");
		System.out.println("Fee :" +calculatefee());
		
	}

}
