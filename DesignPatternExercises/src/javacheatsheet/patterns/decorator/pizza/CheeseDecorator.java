package javacheatsheet.patterns.decorator.pizza;

public class CheeseDecorator extends PizzaDecorator {

	public CheeseDecorator(Pizza pizza) {
		super(pizza);
	}
	
	@Override
	public String add() {
		return "Cheese + " + pizza.add();
	}

}
