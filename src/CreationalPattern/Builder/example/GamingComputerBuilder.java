package CreationalPattern.Builder.example;

public class GamingComputerBuilder implements Builder{

	
	private Computer computer_ = new Computer();
	
	@Override
    public void buildCPU() {
        computer_.setCPU("Gaming CPU");
    }

    @Override
    public void buildRAM() {
        computer_.setRAM("16GB DDR4");
    }

    @Override
    public void buildStorage() {
        computer_.setStorage("1TB SSD");
    }

    @Override
    public Computer getResult() {
        return computer_;
    }
}
