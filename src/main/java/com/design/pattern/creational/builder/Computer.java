package com.design.pattern.creational.builder;

public class Computer {
    // All attributes are final to ensure immutability
    private final String cpu;        // Mandatory
    private final String ram;        // Mandatory
    private final String storage;    // Optional
    private final boolean hasGraphicsCard; // Optional
    private final boolean hasBluetooth;    // Optional

    // Private constructor so it can only be instantiated via the Builder
    private Computer(ComputerBuilder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.hasGraphicsCard = builder.hasGraphicsCard;
        this.hasBluetooth = builder.hasBluetooth;
    }

    // Getters for all attributes

    public String getCpu() {
        return cpu;
    }

    public String getRam() {
        return ram;
    }

    public String getStorage() {
        return storage;
    }

    public boolean isHasGraphicsCard() {
        return hasGraphicsCard;
    }

    public boolean isHasBluetooth() {
        return hasBluetooth;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "cpu='" + cpu + '\'' +
                ", ram='" + ram + '\'' +
                ", storage='" + storage + '\'' +
                ", hasGraphicsCard=" + hasGraphicsCard +
                ", hasBluetooth=" + hasBluetooth +
                '}';
    }

    // Static Inner Builder Class
    public static class ComputerBuilder {
        // Same attributes as the outer class
        private String cpu;
        private String ram;
        private String storage = "256GB SSD"; // Default value
        private boolean hasGraphicsCard;
        private boolean hasBluetooth;


       public ComputerBuilder setCpu(String cpu){
           this.cpu = cpu;
           return this;
       }

        public ComputerBuilder setRam(String ram){
            this.ram = ram;
            return this;
        }

        // Setter methods for optional fields return the builder itself for chaining
        public ComputerBuilder setStorage(String storage) {
            this.storage = storage;
            return this;
        }

        public ComputerBuilder  setHasGraphicsCard(boolean hasGraphicsCard){
            this.hasGraphicsCard = hasGraphicsCard;
            return this;
        }

        public ComputerBuilder setHasBluetooth(boolean hasBluetooth) {
            this.hasBluetooth = hasBluetooth;
            return this;
        }

        // The build method that delivers the final Product object
        public Computer build() {
            if (cpu == null || cpu.isBlank()) {
                throw new IllegalArgumentException( "cpu is required" );
            }
            return new Computer(this);
        }

    }
}
