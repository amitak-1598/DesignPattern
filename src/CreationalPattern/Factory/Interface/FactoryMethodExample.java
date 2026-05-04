package CreationalPattern.Factory.Interface;

public class FactoryMethodExample {

	public static void main(String args[]) {

		Creator creator = new ConcreteCreatorA();
		Product product = creator.postMethod();
		product.display();

	}

}
