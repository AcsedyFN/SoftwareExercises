package javacheatsheet.enumerations;

public class EnumStrategyDemo {

	public static void main(String[] args) {
		MathOperation mo = MathOperation.ADD;
		System.out.println(mo.apply(2, 4));
	}
	
	private interface Operation {
		double apply(double x, double y);
	}

	private enum MathOperation implements Operation { //behaves like strategy pattern, where you can add behavior easily and change it at runtime.
		ADD {
			public double apply(double x, double y) {
				return x + y;
			}
		},
		SUBTRACT {
			public double apply(double x, double y) {
				return x - y;
			}
		},
		MULTIPLY {
			public double apply(double x, double y) {
				return x * y;
			}
		},
		DIVIDE {
			public double apply(double x, double y) {
				return x / y;
			}
		};
	}
}
