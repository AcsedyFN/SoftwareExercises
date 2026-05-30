package javacheatsheet.enumerations;

public class EnumInClassDemo {
	public static void main(String[] args) {
		Shape sp = Shape.CIRCLE;
		sp.draw();
	}
	
	private interface Drawable {
		void draw();
	}

	private enum Shape implements Drawable {
		CIRCLE, SQUARE, TRIANGLE;
		/* important to know: Java creates an instance for every enum value in such a way:
		 * public static final Shape CIRCLE = new Shape();
		 */

		@Override
		public void draw() {
			System.out.println("Drawing " + this.name());
			System.out.println("Which index does the enum value have? " + this.ordinal()); 
			//both of those outputs show, that the reference to the name of the enum and its index position are created under the hood by a constructor
			//this constructor always provides the name and the ordinal position
		}
	}
}
