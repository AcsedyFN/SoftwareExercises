package javacheatsheet.typecasting;

public class TypeCastingOverview {
	/*
	 * Type Casting topics:
	 * 
	 * 1. Primitive Type Casting
	 * 1.1 Widening (Implicit) Casting
	 * When a smaller type is assigned to a larger type - no cast required
	 * 
	 * 1.2 Narrowing (Explicit) Casting
	 * When a larger type is assigned to a smaller type - requires manual cast
	 * 
	 * 1.3 char <-> int
	 * Converting between characters and ASCII values
	 * 
	 * 
	 * 2. Object (Reference) Type Casting
	 * 2.1 Upcasting (Implicit)
	 * Casting a subclass object to a superclass type
	 * 
	 * 2.2 Downcasting (Explicit)
	 * Casting a superclass reference back to a subclass type
	 * 
	 * 2.3 Invalid Downcasting (Runtime Exception)
	 * Can be prevented with "instanceof" check
	 * 
	 * 
	 * 3. Wrapper Class Conversion (Boxing/Unboxing)
	 * 3.1 Autoboxing
	 * Java automatically converts a primitive to its wrapper class
	 * 
	 * 3.2 Unboxing
	 * Converting wrapper back to primitive
	 * 
	 * 
	 * 
	 * 
	 * Autoboxing:
	 * Aspect				Primitive Type (int, char, etc.)	Wrapper Class (Integer, Character, etc.)
		Type				Basic data type						Reference type (Object)
		Stored in			Stack (direct value)				Heap (reference to object)
		Nullable			❌ Cannot be null					✅ Can be null
		Methods Available	❌ No methods						✅ Has methods (e.g., .compareTo(), .toString())
		Used in Collections	❌ Not allowed (pre-Java 5)			✅ Required for generics (e.g., List<Integer>)
		Performance			✅ Faster (no object overhead)		❌ Slightly slower due to object overhead
	 */
}
