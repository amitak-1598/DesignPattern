package CreationalPattern.Factory;

class ConcreteCreatorB extends Creator {

	@Override
	public Product factoryMethod() {
		return new ConcreteProductB();

	}
}
