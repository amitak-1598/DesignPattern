package CreationalPattern.Factory.Example;

public abstract class ShapeCreator {

	public abstract Shape createShape();
	
	
	public void describe() {
		
		Shape shapecreate = createShape();
		shapecreate.describe();
	}
}
