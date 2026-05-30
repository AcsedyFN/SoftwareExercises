package javacheatsheet.enumerations;

public class EnumerationsOverview {
	public static void main(String[] args) {
		/*
		 * Enums cant be extended by classes, but can implement interfaces
		 * 
		 * Different enum variations:
		 * 🔹 Variation 1: Top-Level Enum (Most Common)
			 * 🟢 Use when the enum is shared across multiple classes.
			 * ! Enum is in its own file
		 * 🔹 Variation 2: Enum as Inner Class (Nested, Non-Static)
			 * 🟡 Use when the enum is tightly coupled to the enclosing class and not reused elsewhere.
			 * ! Enum is declared as a private inner class inside an outer class
		 * 🔹 Variation 3: Enum as Static Nested Type
			 * 🔵 Same behavior as inner enum, but technically declared as static.
			 * ! Enums are static implicitly, which means it wouldnt make a difference to declare them static
		 * 🔹 Variation 4: Enum Inside a Method (Local Enum)
			 * 🔴 Rare — use only when the enum is used strictly within one method.
			 * ! The enum is declared directly inside a method and is only used there -> int func() {enum SomeEnum {VAL1, VAL2, VAL3} ... rest of function}
			 * 
		 * Be aware that the following exists:
		 * EnumSet and EnumMap as more efficient ways to have Maps of enums
		 * 
		 * Custom toString method for better readability of this.name()
		 * 
		 * Enums are serializable by default 
		 * 
		 * Enums with Generics, can be combined for flexible logic (type strategies ...)
		 * 
		 * Switching over enums in lambdas or streams can't be done directly. use map() or if/else instead 
		 * 
		 * 
		 */
	}
}
