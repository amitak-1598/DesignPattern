package CreationalPattern.Builder.example;

public interface Builder {

	
	void buildCPU();
	void buildRAM();
	void buildStorage();
	Computer getResult();
}
