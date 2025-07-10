package decoratorPizza;

public abstract class PizzaDecorator extends Pizza{
	protected Pizza pizza;
	
	public PizzaDecorator(Pizza pizza) {
		this.pizza = pizza;
	}
}