/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public class HDD extends Storage {
    
    public HDD(int totalCapacity) {
        super("HDD", totalCapacity);
    }

    
    @Override
    public void readData() {
        System.out.println("Reading data from HDD...");
        System.out.println("HDD read speed: Slow");
    }

    
    @Override
    public void writeData() {
        System.out.println("Writing data to HDD...");
        System.out.println("HDD write speed: Slow");
    }
    
}
