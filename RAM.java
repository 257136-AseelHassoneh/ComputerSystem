/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mac
 */
public class RAM {
    private int totalCapacity;
    private int usedMemory;
    private List<Program> programs;

    public RAM() {
        this.totalCapacity = 0;
        this.usedMemory = 0;
    }

    public RAM(int totalCapacity) {
        if (totalCapacity > 0) {
            this.totalCapacity = totalCapacity;
        } else {
            this.totalCapacity = 0;
        }
        this.usedMemory = 0;
        this.programs=new ArrayList<>();
    }

    public int getTotalCapacity() {
        return this.totalCapacity;
    }

    public void setTotalCapacity(int totalCapacity) {
        if (totalCapacity >= this.usedMemory && totalCapacity > 0) {
            this.totalCapacity = totalCapacity;
        }
        else{
            System.out.println("Not Valid");
        }
    }

    public int getUsedMemory() {
        return this.usedMemory;
    }

    public int getAvailableMemory() {
        return this.totalCapacity - this.usedMemory;
    }

    public boolean allocateMemory(int amount) {
        if (amount <= 0 || amount > this.getAvailableMemory()) {
            return false;
        }
        
        this.usedMemory = this.usedMemory + amount;
        return true;
    }

    public boolean releaseMemory(int amount) {
        if (amount <= 0 || amount > this.usedMemory) {
            return false;
        }
       
        this.usedMemory = this.usedMemory - amount;
        return true;
    }

    public void displayMemoryStatus() {
        System.out.println("Total Capacity: " + this.totalCapacity);
        System.out.println("Used Memory: " + this.usedMemory);
        System.out.println("Available Memory: " + this.getAvailableMemory());
    }
    
}
