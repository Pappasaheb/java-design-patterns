package com.design.pattern.creational.builder;

public class Application {

    public static void main(String[] args) {
        // Building a high-end gaming PC with all options
        Computer gamingPC = new Computer.ComputerBuilder()
                .setCpu("Intel i9")
                .setRam("32GB")
                .setStorage("1TB NVMe SSD")
                .setHasGraphicsCard(true)
                .setHasGraphicsCard(true)
                .build();
        System.out.println(gamingPC);

        Computer officePC = new Computer.ComputerBuilder()
                .setCpu("")
                .setRam("32GB")
                .setStorage("1TB NVMe SSD")
                .setHasGraphicsCard(true)
                .setHasGraphicsCard(true)
                .build();
        System.out.println(officePC);
    }
}
