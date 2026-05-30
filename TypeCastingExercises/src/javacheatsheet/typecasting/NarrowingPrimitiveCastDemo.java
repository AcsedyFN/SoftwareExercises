package javacheatsheet.typecasting;

public class NarrowingPrimitiveCastDemo {
	public static void main(String[] args) {
		/*
		 * 1.2 Narrowing (Explicit) Casting
		 * When a larger type is assigned to a smaller type - requires manual cast
		*/
		
		double value = 203.9999999999999; //one more 9 and it would be 204 after type casting -> rounding to nearest representable binary double
		int i = (int) value;
		System.out.println(i);
		
		
		//Casting int to byte
		int castInt = 121;
		byte myByte = (byte) castInt; //goes from -128 to 127
		System.out.println(myByte);
	}
}
