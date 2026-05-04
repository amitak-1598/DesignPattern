package CreationalPattern.Factory.Interface;

public class ConcreateCreatorB implements Creator{

	
	public Product postMethod() {
		return new ConcreateProductB();
	}
}
