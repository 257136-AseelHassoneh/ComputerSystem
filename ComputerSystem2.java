/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public class ComputerSystem2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    

CPU cpu = new CPU();
RAM ram = new RAM();
Storage storage = new Storage();

Computer myComputer = new Computer("Mac", cpu, ram, storage);

myComputer.displayPowerStatus();
myComputer.powerOn();
myComputer.displayPowerStatus();
myComputer.displayComputerInfo();

    }
}
    

    