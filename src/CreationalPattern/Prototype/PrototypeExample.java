package CreationalPattern.Prototype;

public class PrototypeExample {

	
	public static void main(String[] args) {
		
		
		Shape circlePrototype = new Circle("red");
		
		ShapeClient client = new ShapeClient(circlePrototype);
		
		Shape redCircle = client.createShape();
		
		redCircle.draw();
		
		Shape rectanglePrototype = new Rectangle("Blue");

        ShapeClient rectangleClient = new ShapeClient(rectanglePrototype);

        Shape clonedRectangle = rectangleClient.createShape();

        clonedRectangle.draw();
	}
}
