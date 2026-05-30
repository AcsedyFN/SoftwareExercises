package javacheatsheet.patterns.singleton;

public class HolderIdiom { //this works if the singleton class does not accept any parameters (all params known at compilation)
	private HolderIdiom() {}
	
	private static class Holder { //only nested classes can be declared as static! But they are not static in the sense that they do not have a constructor
		static {
			System.out.println("I run before it all");
		}
		public static final HolderIdiom singleton = new HolderIdiom();
	}
	
	public static HolderIdiom getInstance() {
		return Holder.singleton;
	}
	
	public void someMethod() { System.out.println("Hello"); }
	
	public static void main(String[] args) {
		HolderIdiom.getInstance().someMethod();
		HolderIdiom.getInstance().someMethod(); //the static class is loaded by the class loader, loads it lazily (only once, then the reference will persist)
	} 											//this is why the initializer block only runs once
}
