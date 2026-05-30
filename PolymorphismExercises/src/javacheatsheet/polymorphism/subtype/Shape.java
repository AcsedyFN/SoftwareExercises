package javacheatsheet.polymorphism.subtype;

public interface Shape {
	
	default void draw() {
		System.out.println("I am drawing");
	}
	
	static void renderShape(Shape shape) {
		shape.draw();
	}
}
