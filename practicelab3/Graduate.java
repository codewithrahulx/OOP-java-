package practicelab3;

public class Graduate extends Student {
	String researcharea ;
	int stipend ;
	Graduate(String name , int rollno ,String researcharea , int stipend){
		super(name , rollno);
		if(stipend <0) {
			throw new IllegalArgumentException("Invalid graduate data");
		}
		this.researcharea = researcharea ;
		this.stipend=stipend ;
		
	}
	 double calculatefee() {
		return 50000 - stipend;
	}
	void display() {
		super.display();
		System.out.println("Type graduate");
		System.out.println("Research :" + researcharea );
		System.out.println("Fee :"+ calculatefee());
	}
		
}