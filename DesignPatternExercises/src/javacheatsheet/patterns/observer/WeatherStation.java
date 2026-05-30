package javacheatsheet.patterns.observer;

import java.util.ArrayList;

public class WeatherStation implements WeatherSubject {
	private ArrayList<Observer> observables = new ArrayList<Observer>();
	private float temperature;
	
	@Override
	public void addObserver(Observer o) {
		observables.add(o);
	}

	@Override
	public void removeObserver(Observer o) {
		observables.remove(o);
	}

	@Override
	public void notifyObservers() {	
		for (Observer observer : observables) {
			observer.update(temperature);
		}
	}
	
	public float getTemperature() {
		return temperature;
	}

	public void setTemperature(float temperature) {
		this.temperature = temperature;
		notifyObservers();
	}
	
	public static void main(String[] args) {
		WeatherSubject weatherStation = new WeatherStation(); //program to an interface, not an implementation
		weatherStation.addObserver(new PhoneDisplay());
		weatherStation.addObserver(new WindowDisplay());
		weatherStation.setTemperature(24);
	}
}

