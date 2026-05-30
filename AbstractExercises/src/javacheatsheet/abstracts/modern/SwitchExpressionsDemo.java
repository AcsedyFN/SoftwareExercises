package javacheatsheet.abstracts.modern;

/*
 * This class is used to illustrate the new way of using switch case logic with ->, preventing fallthrough without break statement
 * and how it can also be used to directly return a value from a switch case. When a case is not a single liner, then yield is used for the return value.
 * 
 * 
 */
public class SwitchExpressionsDemo {
	
	public static Integer giveInt() {
		int i = 3;
		Integer myInt = i;
		
		return switch(myInt) {
		case 1 -> 100;
		case 2 -> 200;
		case 3 -> 300;
		default -> {
			System.out.println("No input detected");
			yield null;
			}
		};
	}
	
	public static String giveString() {
		enum StringerinoCappucino {
			YES, NO;
		}
		
		StringerinoCappucino makeString = StringerinoCappucino.YES;
		
		String str = switch(makeString) { //this shows that value assignment is also possible with switch case statements
		case NO -> "No string could be made";
		case YES -> "The string has been made";
		default -> "";
		};
		
		return str;
	}
	
	public static void main(String[] args) {
		System.out.println(giveInt());
		System.out.println(giveString());
	}
}
