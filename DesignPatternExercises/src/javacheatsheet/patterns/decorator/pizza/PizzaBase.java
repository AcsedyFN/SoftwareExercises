package javacheatsheet.patterns.decorator.pizza;

public class PizzaBase extends Pizza {
	private String pizzaType;
	
	public PizzaBase(String pizzaType){
		this.pizzaType = pizzaType;
	}

	@Override
	public String add() {
		return pizzaType;
	}
	
	
}
