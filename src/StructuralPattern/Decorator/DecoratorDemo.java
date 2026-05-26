package StructuralPattern.Decorator;

public class DecoratorDemo {

	public static void main(String[] args) {

		Coffee coffee = new SimpleCoffee();

		System.out.println("Cost: $" + coffee.getCost() + "; Description: " + coffee.getDescription());

		// Decorate it with milk
		coffee = new Milk(coffee);
		System.out.println("Cost: $" + coffee.getCost() + "; Description: " + coffee.getDescription());

		// Decorate it with sugar
		coffee = new Sugar(coffee);
		System.out.println("Cost: $" + coffee.getCost() + "; Description: " + coffee.getDescription());
	}
}
