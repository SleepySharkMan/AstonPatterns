package patterns;

public final class Adapter {
    private Adapter() {
    }

    public interface ModernPrinter {
        void print(String document);
    }

    public static final class LegacyPrinter {
        public void printText(String text) {
            System.out.println("Legacy printer: " + text);
        }
    }

    public static final class LegacyPrinterAdapter implements ModernPrinter {
        private final LegacyPrinter legacyPrinter;

        public LegacyPrinterAdapter(LegacyPrinter legacyPrinter) {
            this.legacyPrinter = legacyPrinter;
        }

        @Override
        public void print(String document) {
            legacyPrinter.printText(document);
        }
    }

}
