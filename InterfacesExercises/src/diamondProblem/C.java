package diamondProblem;

public class C implements A, B {
	
	@Override
	public void show() {
		A.super.show();
	}
	
	public static void main(String[] args) {
		C c = new C();
		c.show();
	}
	
}
