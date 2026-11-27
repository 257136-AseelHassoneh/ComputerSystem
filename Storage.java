/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public class Storage {
     private String deviceName;
    private int totalCapacity;
    private int usedSpace;

    public Storage() {
        this.deviceName = "";
        this.totalCapacity = 0;
        this.usedSpace = 0;
    }

    public Storage(String name, int totalCapacity) {
        this.deviceName = name;
        if (totalCapacity > 0) {
            this.totalCapacity = totalCapacity;
        } else {
            this.totalCapacity = 0;
        }
        this.usedSpace = 0;
    }

    public String getName() {
        return this.deviceName;
    }

    public void setName(String type) {
        this.deviceName = type;
    }

    public int getTotalCapacity() {
        return this.totalCapacity;
    }

    public void setTotalCapacity(int totalCapacity) {
        if (totalCapacity >= this.usedSpace && totalCapacity > 0) {
            this.totalCapacity = totalCapacity;
        }
    }

    public int getUsedSpace() {
        return this.usedSpace;
    }

    public int getFreeSpace() {
        return this.totalCapacity - this.usedSpace;
    }

    public boolean saveData(int size) {
        if (size <= 0) {
            return false;
        }
        if (size > this.getFreeSpace()) {
            return false;
        }
        this.usedSpace = this.usedSpace + size;
        return true;
    }

    public boolean deleteData(int size) {
        if (size <= 0) {
            return false;
        }
        if (size > this.usedSpace) {
            return false;
        }
        this.usedSpace = this.usedSpace - size;
        return true;
    }

    public void displayStorageInfo() {
        System.out.println("Storage Type: " + this.deviceName);
        System.out.println("Total Capacity: " + this.totalCapacity);
        System.out.println("Used Space: " + this.usedSpace);
        System.out.println("Free Space: " + this.getFreeSpace());
    }
    
}
