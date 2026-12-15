package Module_3.Builder;

public class ComputerBuilder {
    private String productName;
    private int ram;
    private int memory;
    private int cpu;
    private int gpuRam;
    private int price;

    public ComputerBuilder() {
    }

    public ComputerBuilder setProductName(String productName) {
        this.productName = productName;
        return this;
    }

    public ComputerBuilder setRam(int ram) {
        this.ram = ram;
        return this;
    }

    public ComputerBuilder setMemory(int memory) {
        this.memory = memory;
        return this;
    }

    public ComputerBuilder setCpu(int cpu) {
        this.cpu = cpu;
        return this;
    }

    public ComputerBuilder setGpuRam(int gpuRam) {
        this.gpuRam = gpuRam;
        return this;
    }

    public ComputerBuilder setPrice(int price) {
        this.price = price;
        return this;
    }

    public Computer build() {
        return new Computer(productName, ram, memory, cpu, gpuRam, price );
    }
}
