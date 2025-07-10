package polymorph1;

public class Main {
	public static void main(String[] args) {
		
		//Basic polymorphism with superclass
		Shape shape = new Circle(); 
		Shape.renderShape(shape);
		
		//Array of objects with polymorphism
		Shape[] shapes = {new Circle(), new Rectangle(), new Circle()};
		
		for (Shape s : shapes) {
			s.draw();
		}
	}
}
