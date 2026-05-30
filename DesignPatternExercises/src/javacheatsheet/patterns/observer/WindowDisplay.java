package javacheatsheet.patterns.observer;

public class WindowDisplay implements Observer {

	@Override
	public void update(float temperature) {
		System.out.println("The temperature is now: " + temperature + " on the display");
	}

}
