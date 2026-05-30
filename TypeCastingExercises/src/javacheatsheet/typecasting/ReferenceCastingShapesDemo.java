package javacheatsheet.typecasting;

class Vehicle {
    void start() {
        System.out.println("Vehicle starting");
    }
}

class Car extends Vehicle {
    void start() {
        System.out.println("Car starting");
    }
    
    void playRadio() {
        System.out.println("Playing car radio");
    }
}

class Bike extends Vehicle {
    void start() {
        System.out.println("Bike starting");
    }
}

public class ReferenceCastingShapesDemo {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Car(),    // Upcasted
            new Bike(),   // Upcasted
            new Vehicle()
        };

        for (Vehicle v : vehicles) {
            v.start();  // Calls the correct overridden method
            
            if (v instanceof Car) {
                ((Car) v).playRadio();  // Safe downcast
            }

        }
    }
}


