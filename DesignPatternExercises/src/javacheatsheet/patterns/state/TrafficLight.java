package javacheatsheet.patterns.state;

public class TrafficLight {

	private State state;
	
	public TrafficLight(State state) {
		this.state = state;
	}
	
	public void setState(State state) {
		this.state = state;
	}
	
	public void report() {
		state.report();
	}
	
	public void next() {
		state.next(this);
	}
	
	public static void main(String[] args) {
		TrafficLight traffic = new TrafficLight(new RedState());
		for(int i = 0; i < 6; i++) {
			traffic.report();
			traffic.next();
		}
	}
}
