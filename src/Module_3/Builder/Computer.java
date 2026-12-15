package Module_3.Builder;

public class Computer {
    private final String productName;
    private final int ram;
    private final int memory;
    private final int cpu;
    private final int gpuRam;
    private final int price;


    public Computer(String productName, int ram, int memory, int cpu, int gpuRam, int price) {
        this.productName = productName;
        this.ram = ram;
        this.memory = memory;
        this.cpu = cpu;
        this.gpuRam = gpuRam;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public int getRam() {
        return ram;
    }

    public int getMemory() {
        return memory;
    }

    public int getCpu() {
        return cpu;
    }

    public int getGpuRam() {
        return gpuRam;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Собран " + productName + ": " +
                "ОЗУ = " + ram + " гб" +
                ", Память = " + memory + " гб" +
                ", Кол-во ядер = " + cpu +
                ", Видеопамять = " + gpuRam + " гб" +
                ", Стоимость = " + price + " рублей.";
    }
}
