package Module_3.Adapter;

public class Printer implements ModernPrinter {
    LegacyPrinter legacyPrinter;

    public Printer(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void printNew() {
        legacyPrinter.printOld();
    }


}
