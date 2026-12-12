/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public class SSD extends Storage  {
   

    public SSD(int totalCapacity) {
        super("SSD", totalCapacity);
    }

    @Override
    public void readData() {
        System.out.println("Reading data from SSD...");
        System.out.println("SSD read speed: Fast");
    }

    @Override
    public void writeData() {
        System.out.println("Writing data from SSD...");
        System.out.println("SSD write speed: Fast");
    }
}