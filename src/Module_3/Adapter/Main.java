package Module_3.Adapter;

public class Main {
    public static void main(String[] args) {
        LegacyPrinter legacyPrinter = new LegacyPrinter();

        ModernPrinter printer = new Printer(legacyPrinter);
        printer.printNew();

    }
}
