package javacheatsheet.patterns.decorator.pizza;

public class EggDecorator extends PizzaDecorator {

	public EggDecorator(Pizza pizza) {
		super(pizza);
	}
	
	@Override
	public String add() {
		return "Egg +" + pizza.add();
	}

}
