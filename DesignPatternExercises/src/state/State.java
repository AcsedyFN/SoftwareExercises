package state;

public interface State {
	void next(TrafficLight light);
	void report();
}
