package javacheatsheet.interfaces;

public interface Vehicle {
	void start();
}

class Car implements Vehicle {
	
	@Override
	public void start() {
		System.out.println("Car started");
	}
}
