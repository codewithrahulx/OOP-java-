package super_keywordprogram;

public class car extends vehicle{
	int gear;
	car(String c , double w , int g ){
		super(c , w);
		gear=g;
	}
	void attribute() {
		super.attribute();
		System.out.println("Gear :"+gear);
	}
}
