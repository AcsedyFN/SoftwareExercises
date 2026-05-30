package javacheatsheet.patterns.state;

public class RedState implements State {

	@Override
	public void next(TrafficLight light) {
		light.setState(new GreenState());
	}

	@Override
	public void report() {
		System.out.println("Red Light");
	}

}
