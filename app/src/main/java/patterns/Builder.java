package patterns;

public final class Builder {
    private Builder() {
    }

    public static final class Computer {
        private final String cpu;
        private final int ramGb;
        private final int storageGb;
        private final boolean hasGpu;

        private Computer(ComputerBuilder builder) {
            cpu = builder.cpu;
            ramGb = builder.ramGb;
            storageGb = builder.storageGb;
            hasGpu = builder.hasGpu;
        }

        @Override
        public String toString() {
            return "Computer{cpu='" + cpu + "', ramGb=" + ramGb
                    + ", storageGb=" + storageGb + ", hasGpu=" + hasGpu + "}";
        }
    }

    public static final class ComputerBuilder {
        private String cpu = "Intel i5";
        private int ramGb = 8;
        private int storageGb = 256;
        private boolean hasGpu;

        public ComputerBuilder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public ComputerBuilder ramGb(int ramGb) {
            this.ramGb = ramGb;
            return this;
        }

        public ComputerBuilder storageGb(int storageGb) {
            this.storageGb = storageGb;
            return this;
        }

        public ComputerBuilder withGpu() {
            hasGpu = true;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }

    public static ComputerBuilder computer() {
        return new ComputerBuilder();
    }

}
