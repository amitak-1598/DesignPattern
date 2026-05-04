package CreationalPattern.Singleton;

public class StaticBlockSingleton {

	
	private static StaticBlockSingleton instance;
	
	private StaticBlockSingleton() {}
	
	static {
		try {
			instance = new StaticBlockSingleton();
		}catch(Exception e) {
			throw new RuntimeException("Exception ocurred in creating singleton instance");
		}
	}
	
	public static StaticBlockSingleton getInstance() {
		return instance;
	}
}
