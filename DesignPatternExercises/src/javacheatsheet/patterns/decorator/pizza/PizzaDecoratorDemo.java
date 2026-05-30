package javacheatsheet.patterns.decorator.pizza;

public class PizzaDecoratorDemo {

	public static void main(String[] args) {
		Pizza pizza = new CheeseDecorator(new SalamiDecorator(new EggDecorator(new PizzaBase(" Margherita base"))));
		System.out.println(pizza.add());
	}

}
