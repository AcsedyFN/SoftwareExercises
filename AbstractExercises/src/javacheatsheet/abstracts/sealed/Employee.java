package javacheatsheet.abstracts.sealed;

public sealed abstract class Employee implements Taxable permits FullTimeEmployee, PartTimeEmployee {
	
	@Override //optional here, because it is an abstract declaration
	public abstract double getTax();
	
	public static void main(String[] args) {
		Employee alice = new FullTimeEmployee();
		System.out.println(alice.getTax());
	}
}

final class FullTimeEmployee extends Employee {
	@Override
	public double getTax() { return 5; }
}

final class PartTimeEmployee extends Employee {
	@Override
	public double getTax() { return 2; }
}

