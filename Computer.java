/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public class Computer {
     private String model;
    private boolean powerStatus;
    private CPU Cpu;
    private RAM Ram;
    private Storage storage;

    public Computer() {
        this.model = "";
        this.powerStatus = false;
        this.Cpu = new CPU();
        this.Ram = new RAM();
        this.storage = new Storage();
    }

    public Computer(String model, CPU cpu, RAM ram, Storage storage) {
        this.model = model;
        this.powerStatus = false;
        this.Cpu = cpu;
        this.Ram = ram;
        this.storage = storage;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public boolean getPowerStatus() {
        return powerStatus;
    }

    public void setPowerStatus(boolean powerStatus) {
        this.powerStatus = powerStatus;
    }

    public CPU getCpu() {
        return Cpu;
    }

    public void setCpu(CPU cpu) {
        this.Cpu = cpu;
    }

    public RAM getRam() {
        return Ram;
    }

    public void setRam(RAM ram) {
        this.Ram = ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    public void powerOn() {
        powerStatus = true;
        Cpu.resetRegisters();
        System.out.println(model + " is ON.");
    }

    public void powerOff() {
        powerStatus = false;
        System.out.println(model + " is OFF.");
    }

    public void displayPowerStatus() {
        if (powerStatus) {
            System.out.println("Power Status: ON");
        } else {
            System.out.println("Power Status: OFF");
        }
    }
    public void displayComputerInfo() {
    System.out.println(" Computer Specifications ");
    System.out.println("Model: " + model);
    displayPowerStatus();
    if (Cpu != null) {
        Cpu.displaySpecs();
    }
    if (Ram != null) {
        Ram.displayMemoryStatus();
    }
    if (storage != null) {
        storage.displayStorageInfo();
    }
}
    
}
