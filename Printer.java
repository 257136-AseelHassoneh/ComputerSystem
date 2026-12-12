/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public class Printer implements Connectable  {
    
   
    private String deviceName;
    private boolean connected;

    public Printer(String deviceName) {
        this.deviceName = deviceName;
        this.connected = false;
    }

    @Override
    public void connect() {
        this.connected = true;
        System.out.println(deviceName + " (Printer) is connected.");
    }

    @Override
    public void disconnect() {
        this.connected = false;
        System.out.println(deviceName + " (Printer) is disconnected.");
    }

    @Override
    public boolean isConnected() {
        return this.connected;
    }

    @Override
    public String getDeviceName() {
        return this.deviceName;
    }
}
    
    

