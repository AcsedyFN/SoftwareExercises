package javacheatsheet.interfaces.diamond;

public class DiamondResolutionDemo implements ConflictingInterfaceA, ConflictingInterfaceB {
	
	@Override
	public void show() {
		ConflictingInterfaceA.super.show();
	}
	
	public static void main(String[] args) {
		C c = new C();
		c.show();
	}
	
}
