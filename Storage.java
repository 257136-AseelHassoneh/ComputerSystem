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
public abstract class  Storage {
     private String deviceName;
    private int totalCapacity;
    private int usedSpace;
    private List<Program> programs;

    public Storage() {
        this.deviceName = "";
        this.totalCapacity = 0;
        this.usedSpace = 0;
        this.programs=new ArrayList<>();
    }

    public Storage(String name, int totalCapacity) {
        this.deviceName = name;
        if (totalCapacity > 0) {
            this.totalCapacity = totalCapacity;
        } else {
            this.totalCapacity = 0;
        }
        this.usedSpace = 0;
         this.programs=new ArrayList<>();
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
    
      public abstract void readData();

      public abstract void writeData();
      
     
public void storeProgram(Program program) throws Exception {
    if (program.getSize() <= getFreeSpace()) {
        programs.add(program);
        this.usedSpace += program.getSize();
    }
}
/*public void storeProgram(Program program) {
    try {
        if (program.getSize() <= getFreeSpace()) {
            programs.add(program);
            this.usedSpace += program.getSize();
        }
    } catch (NullPointerException ex) {
        System.out.println("Null program: " + ex.getMessage());
    } catch (Exception ex) {
        System.out.println("Error: " + ex.getMessage());
    }
} */



public Program getProgram(String name) {
    for (Program p : programs) {
        if (p.getName().equalsIgnoreCase(name)) {
            return p;
        }
    }
    return null;
}

public void listPrograms() {
    System.out.println(programs);

}
    public void displayStorageInfo() {
        System.out.println("Storage Type: " + this.deviceName);
        System.out.println("Total Capacity: " + this.totalCapacity);
        System.out.println("Used Space: " + this.usedSpace);
        System.out.println("Free Space: " + this.getFreeSpace());
    }
    
}
