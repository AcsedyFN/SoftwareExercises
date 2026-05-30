package javacheatsheet.generics;

public class BoundedGenericDemo <T extends Number> { //ensures that T is a Number type (e.g. Integer, Double, ... )
	private T number;
	public void set(T number) { this.number = number; }
	public T get() { return number; }
}

class ClassBox <C extends Coffee> { //ensures that T is of type Coffee
	private C coffee;
	public void set(C coffee) { this.coffee = coffee; }
	public C get() { return coffee; }
}

class Coffee { //could have subclasses or could be decorated 
	private String coffeeType;
	private String coffeeTemp;
	private String coffeeStrength;
	private String ingredients;

	public Coffee(String coffeeType, String coffeeTemp, String coffeeStrength, String ingredients) {
		super();
		this.coffeeType = coffeeType;
		this.coffeeTemp = coffeeTemp;
		this.coffeeStrength = coffeeStrength;
		this.ingredients = ingredients;
	}
	
	public String getCoffeeType() {
		return coffeeType;
	}

	public void setCoffeeType(String coffeeType) {
		this.coffeeType = coffeeType;
	}

	public String getCoffeeTemp() {
		return coffeeTemp;
	}

	public void setCoffeeTemp(String coffeeTemp) {
		this.coffeeTemp = coffeeTemp;
	}

	public String getCoffeeStrength() {
		return coffeeStrength;
	}

	public void setCoffeeStrength(String coffeeStrength) {
		this.coffeeStrength = coffeeStrength;
	}

	public String getIngridients() {
		return ingredients;
	}

	public void setIngridients(String ingredients) {
		this.ingredients = ingredients;
	}

	
}

