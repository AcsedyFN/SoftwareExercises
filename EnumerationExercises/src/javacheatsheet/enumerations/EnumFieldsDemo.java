package javacheatsheet.enumerations;

public class EnumFieldsDemo {
	public static void main(String[] args) {
		for (TrafficLight light : TrafficLight.values()) {
			System.out.println(light + ":");
			System.out.println(" Duration: " + light.getDuration() + " seconds");
			System.out.println(" Action: " + light.getAction());
		}
	}
	
	private enum TrafficLight { //would be the same as private static enum TrafficLight -> because enums are implicitly static!
		RED(5, "Stop"), YELLOW(1, "Ready"), GREEN(3, "Go");

		private final int duration;
		private final String action;
		
		TrafficLight(int duration, String action) {
			this.duration = duration;
			this.action = action;
		}

		public int getDuration() {
			return duration;
		}

		public String getAction() {
			return action;
		}

	}
}
