package javacheatsheet.typecasting;

class Shape1 {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle1 extends Shape1 {
    void radius() {
        System.out.println("Circle radius");
    }
}

public class InstanceofMethodDowncastDemo {
    static void processShape(Shape1 s) {
        if (s instanceof Circle1) {
        	Circle1 c = (Circle1) s;
            c.radius();
        }
    }

    public static void main(String[] args) {
    	Shape1 s = new Circle1();  // Upcast
    	s.draw();
        processShape(s);         // Downcast inside method
    }
}
