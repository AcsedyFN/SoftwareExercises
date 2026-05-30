package javacheatsheet.patterns.state;

public class GreenState implements State {

	@Override
	public void next(TrafficLight light) {
		light.setState(new YellowState());
	}

	@Override
	public void report() {
		System.out.println("Green light");
	}

}
