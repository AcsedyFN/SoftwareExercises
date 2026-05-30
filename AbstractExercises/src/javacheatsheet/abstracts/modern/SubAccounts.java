package javacheatsheet.abstracts.modern;

public enum SubAccounts {
	SAVINGS{
		@Override
		public void calculateInterest(double balance) {
			System.out.println("Your interest on your savings account is 3%, resulting in: " + balance*0.03 + " p.a.");
		}
	},
	
	CHECKING{
		@Override
		public void calculateInterest(double balance) {
			System.out.println("Your interest on your checking account is 1%, resulting in: " + balance*0.01 + " p.a.");
		}
	};
	
	
	
	public abstract void calculateInterest(double balance);
}
