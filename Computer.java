/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

import java.util.ArrayList;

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
    private ArrayList<Connectable> devices;
    

    public Computer() {
        this.model = "";
        this.powerStatus = false;
        this.Cpu = new CPU();
        this.Ram = new RAM();
        this.devices = new ArrayList<>();
       
    }

    public Computer(String model, CPU cpu, RAM ram, Storage storage) {
        this.model = model;
        this.powerStatus = false;
        this.Cpu = cpu;
        this.Ram = ram;
        this.storage = storage;
        this.devices=new ArrayList<>();
        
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
    public void connectDevice(Connectable device) {

    if (device != null && !devices.contains(device)) {
        devices.add(device);
        device.connect();
    }
}

public void disconnectDevice(Connectable device) {

    if (devices.contains(device)) {
        device.disconnect();
        devices.remove(device);
    }
}

public void displayConnectedDevices() {

    System.out.println("Connected Devices:");

    for (Connectable device : devices) {
        System.out.println(device.getDeviceName());
    }
}

public boolean replaceStorage(Storage newStorage) {
    try {
        if (powerStatus || newStorage == null) {
            System.out.println("Cannot replace storage ");
            return false;
        }
        this.storage = newStorage;
        return true;
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
        return false;
    }
}

public boolean replaceRAM(RAM newRam) {
    try {
        if (powerStatus || newRam == null) {
            System.out.println("Cannot replace RAM ");
            return false;
        }
        this.Ram = newRam;
        return true;
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
        return false;
    }
}

public boolean replaceCPU(CPU newCpu) {
    try {
        if (powerStatus || newCpu == null) {
            System.out.println("Cannot replace CPU ");
            return false;
        }
        this.Cpu = newCpu;
        return true;
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
        return false;
    }
}

}
