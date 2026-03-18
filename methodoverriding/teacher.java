package methodoverriding;

public class teacher extends person {
	String qualification;
	//override
	
	void displayinformation(){
		System.out.println("Name :" +name);
		System.out.println("Age :"+age);
		System.out.println("Qualification :"+qualification);
	}

}
