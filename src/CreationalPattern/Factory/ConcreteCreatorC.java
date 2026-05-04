package CreationalPattern.Factory;

public class ConcreteCreatorC extends Creator {

	@Override
	public Product factoryMethod() {
		return new ConcreteProductC();
	}

}
