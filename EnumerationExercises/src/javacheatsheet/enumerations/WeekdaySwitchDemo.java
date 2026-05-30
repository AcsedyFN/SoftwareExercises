package javacheatsheet.enumerations;

public class WeekdaySwitchDemo {
	public static void main(String[] args) {
		Day day = Day.THURSDAY;
		switch(day) {
		case MONDAY: 
			System.out.println("Monday");
			break;
		case TUESDAY:
			System.out.println("Tuesday");
			break;
		case WEDNESDAY: 
			System.out.println("Wednesday");
			break;
		case THURSDAY:
			System.out.println("Thursday");
			break;
		case FRIDAY: 
			System.out.println("Friday");
			break;
		case SATURDAY:
			System.out.println("Saturday");
			break;
		case SUNDAY: 
			System.out.println("Sunday");
			break;
		}
	}
	
	private enum Day {
		MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
	}
	
	
}
