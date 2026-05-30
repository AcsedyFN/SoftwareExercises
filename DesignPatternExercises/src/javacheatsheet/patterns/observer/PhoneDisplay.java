package javacheatsheet.patterns.observer;

public class PhoneDisplay implements Observer {

	@Override
	public void update(float temperature) {
		System.out.println("The temperature is now: " + temperature + " on the phone");
	}

}
