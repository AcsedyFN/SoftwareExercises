package javacheatsheet.typecasting;

class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a circle");
    }
}

public class DowncastInMethodDemo {
    public static void main(String[] args) {
        Shape shape = new Circle();  // Upcasting
        shape.draw();  // Output: Drawing a circle
        
        
        //equivalent but written out version
        Circle circle = new Circle();
        Shape myShape = new Shape();
        myShape = circle;
        //equivalent: myShape = (Shape) circle; --> this is explicit casting syntax, but redundant for the compiler. it helps understand though
        myShape.draw();
    }
}


