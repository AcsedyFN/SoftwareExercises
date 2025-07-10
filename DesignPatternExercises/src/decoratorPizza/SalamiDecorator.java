package decoratorPizza;

public class SalamiDecorator extends PizzaDecorator {
	
	public SalamiDecorator(Pizza pizza) {
		super(pizza);
	}
	
	@Override
	public String add() {
		return "Salami + " + pizza.add();
	}

}
