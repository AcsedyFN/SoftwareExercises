package thepackage;

public class Infos {
	/*
	 * Use of @Override is not necessary to compile, but it is helpful to enforce
	 * that the method truly overwrites one in an interface. It helps to identify
	 * typos and throws a specific, identifiable error.
	 * 
	 * 
	 * Class instantiation options: Pattern Anonymous subclass? Notes class A { ...
	 * } + new A() ❌ No Regular object creation class A { { ... } } + new A() ❌ No
	 * Instance initializer runs, but no subclass new A() { ... } ✅ Yes Anonymous
	 * subclass defined inline new A() {{ ... }} ✅ Yes Anonymous subclass with
	 * initializer block
	 * 
	 * 
	 * 
	 * Initializer Block explanation:
	 * 
	 * An initializer block is can be either static {} or dynamic {}. It is code
	 * executed before the constructor runs. It can override methods, etc. Useful
	 * for: Shared setup logic across multiple constructors; Complex field
	 * initialization not suitable for field declarations.
	 * 
	 * 
	 * 
	 * Anonymous subclasses explanation:
	 * 
	 * A class, which can also be created with an initializer block or without one
	 * inside the instantiation syntax. It is: Defined and instantiated in a single
	 * expression; Used to override methods or customize behavior without creating a
	 * full subclass. Useful for: Event handlers; Quick one-time overrides;
	 * Customizing objects without polluting the codebase with named subclasses
	 * 
	 * 
	 * 
	 */
}
