package javacheatsheet.polymorphism.strategy;

public enum PaymentMethod {
	
	CREDIT{
		@Override
		public void pay(double amount) {
			System.out.println("Credit payment initiated\nAmount: " + amount);
		}
	}, 
	
	CASH{
		@Override
		public void pay(double amount) {
			System.out.println("Cash payment initiated\nAmount: " + amount);
		}
	};
	
	
	public abstract void pay(double amount);
}
