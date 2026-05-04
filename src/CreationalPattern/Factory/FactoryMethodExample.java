package CreationalPattern.Factory;

public class FactoryMethodExample {

	public static void main(String[] args) {

		Creator creatorA = new ConcreteCreatorA();
		Product productA = creatorA.factoryMethod();
		productA.display();

		Creator creatorB = new ConcreteCreatorB();
		Product productB = creatorB.factoryMethod();
		productB.display();

		Creator creatorC = new ConcreteCreatorC();
		Product productC = creatorC.factoryMethod();
	      productC.display();
	}

}
