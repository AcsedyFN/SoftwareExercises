package javacheatsheet.patterns.decorator.pizza;

public abstract class PizzaDecorator extends Pizza{
	protected Pizza pizza;
	
	public PizzaDecorator(Pizza pizza) {
		this.pizza = pizza;
	}
}