package praticelab;

public class dog extends Animal{
	
		private String breed;
		
		public dog(String name , int age , String breed) {
			super(name , age );
			this.breed = breed;
			System.out.println("Dog constructor called");
		}
		public void makesound() {
			System.out.println(name +"says woof woof");
		}
		public  void display() {
			super.display();
			System.out.println("Breed" + breed);
		}
	}

