package javacheatsheet.patterns.state;

public class YellowState implements State {

	@Override
	public void next(TrafficLight light) {
		light.setState(new RedState());
	}

	@Override
	public void report() {
		System.out.println("Yellow light");
	}

}
