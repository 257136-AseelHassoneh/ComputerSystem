/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
import java.util.Scanner;

public class ComputerSystem2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Storage hdd = new HDD(512);
        Storage ssd = new SSD(256);

        CPU cpu1 = new CPU("i5", 4, 3.2, 0, 0);
        RAM ram1 = new RAM(16);

        CPU cpu2 = new CPU("i7", 8, 3.8, 0, 0);
        RAM ram2 = new RAM(32);

        Computer pc1 = new Computer("PC1", cpu1, ram1, hdd);
        Computer pc2 = new Computer("PC2", cpu2, ram2, ssd);

        while (true) {
            System.out.println("1- Turn On");
            System.out.println("2- Turn Off");
            System.out.println("3- Show Info");
            System.out.println("4- Test RAM & Storage");
            System.out.println("5- Test Replace Parts & Devices");
            System.out.println("6- Exit");
            System.out.print("Choice: ");

            int ch = in.nextInt();

            switch (ch) {
                case 1:
                    pc1.powerOn();
                    break;

                case 2:
                    pc1.powerOff();
                    break;

                case 3:
                    pc1.displayComputerInfo();
                    break;

                case 4:
                ram1.displayMemoryStatus();
                ram1.allocateMemory(4);
                ram1.releaseMemory(2);
                ram1.displayMemoryStatus();
                  hdd.displayStorageInfo();
                   hdd.saveData(50);
                  hdd.deleteData(20);
                 hdd.displayStorageInfo();
                 hdd.readData();
                  hdd.writeData();
                   ssd.readData();
                  ssd.writeData();
                  
                  
                   break;
                   

                case 5:
                    System.out.println(pc1.replaceStorage(ssd));
                    System.out.println(pc1.replaceRAM(ram2));
                    System.out.println(pc1.replaceCPU(cpu2));

                   pc1.powerOff();
                    System.out.println(pc1.replaceStorage(ssd));
                    System.out.println(pc1.replaceRAM(ram2));
                    System.out.println(pc1.replaceCPU(cpu2));
               Connectable d1 = new Keyboard("KB");
               Connectable d2 = new Printer("KB2");
                  pc1.connectDevice(d1);
                  pc1.connectDevice(d2);
                  pc1.displayConnectedDevices();
                  pc1.disconnectDevice(d1);
                   pc1.displayConnectedDevices(); 
                   
                      break;

                case 6:
                    System.exit(0);
                    return;

                default:
                    System.out.println("Not Valid ");
            }
        }
    }
} 