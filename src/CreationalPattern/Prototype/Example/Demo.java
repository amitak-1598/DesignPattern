package CreationalPattern.Prototype.Example;

public class Demo {

	public static void main(String[] args) {

		Resume originalResume = new Resume("Template User","template@gmail.com", "Java, Spring Boot", "2 Years Experience");

		Resume clonedResume = (Resume) originalResume.cloneResume();

		clonedResume.setName("Amit Kumar");
		clonedResume.setEmail("amit@gmail.com");

		System.out.println("Original Resume:");
		System.out.println(originalResume);

		System.out.println("\nCloned Resume:");
		System.out.println(clonedResume);
	}
}
