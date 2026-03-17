package static_variablepart2;

public class Student {
	 static int count =0;
	Student(){
		count++;
	}
	void total() {
		System.out.println("Total students :" +count);
	}
}
