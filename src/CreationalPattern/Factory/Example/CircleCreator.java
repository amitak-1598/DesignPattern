package CreationalPattern.Factory.Example;

public class CircleCreator extends ShapeCreator{

	
	
	@Override 
	public Shape createShape() {
		return new Circle(5);
	}
}
