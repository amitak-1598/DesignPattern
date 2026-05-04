package CreationalPattern.Factory.Interface;

public class ConcreteCreatorA  implements Creator{

	@Override
	public Product postMethod() {
		return new ConcreateProductA();
	}

}
