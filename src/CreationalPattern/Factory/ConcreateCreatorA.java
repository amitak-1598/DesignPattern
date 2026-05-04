package CreationalPattern.Factory;

class ConcreteCreatorA extends Creator {
	
	
    @Override
    public Product factoryMethod() {
        return new ConcreteProductA();
    }
}