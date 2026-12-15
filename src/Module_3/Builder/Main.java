package Module_3.Builder;

public class Main {
    public static void main(String[] args) {
        System.out.println("Сборка офисного компьютера!");

        ComputerBuilder computerBuilder = new ComputerBuilder()
                                            .setProductName("Офисный компьютер")
                                            .setRam(8)
                                            .setCpu(4)
                                            .setMemory(512)
                                            .setGpuRam(2)
                                            .setPrice(18990);

        System.out.println(computerBuilder.build());
    }
}
