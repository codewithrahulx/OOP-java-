package classmethod;

public class test {
	public static void main(String [] args) {
		Teacher teacher1= new Teacher();
		
		//teacher1.name="Rahul";
		//teacher1.gender="Male";
		//teacher1.phone=1234658;
		
		teacher1.setinformation("Rahul" , "Male" , 2154425);
		teacher1.displayinformation();
		//System.out.println("name :"+teacher1.name);
		//System.out.println("Gender:"+teacher1.gender);
		//System.out.println("Phone :"+teacher1.phone);//
	}
}
