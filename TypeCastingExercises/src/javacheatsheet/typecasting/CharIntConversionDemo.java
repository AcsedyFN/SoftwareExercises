package javacheatsheet.typecasting;

public class CharIntConversionDemo {
	public static void main(String[] args) {
		/*
		 * 1.3 char <-> int
		 * Converting between characters and ASCII values
		*/
		
		char ch = 'A';
		System.out.println((int) ch);
		
		int asciiChar = 65;
		System.out.println((char) asciiChar);
		
		System.out.println("Alphabet Print:");
		
		char firstChar = 'A';
		char lastChar = 'Z';
		
		for(int i = (int) firstChar; i < (int) lastChar + 1; i++) {
			System.out.println((char) i);
		}
	}
}
