package thepackage;

public class Exercise1 {
	public static void main(String[] args) {
		/*
		 * 1. Primitve Type Casting
		 * 1.1 Widening (Implicit) Casting
		 * When a smaller type is assigned to a larger type - no cast required
		*/
		
		byte b = 127;
		short s = b;
		int i = s;
		System.out.println(b + " " + s + " " + i);
	}
}
