package CreationalPattern.Factory.Example;

public class ShapeFactoryDemo {

	
	public static void main(String[] args) {
		
		
		ShapeCreator creator;
		
		creator = new CircleCreator();
		creator.describe();
	}
}
