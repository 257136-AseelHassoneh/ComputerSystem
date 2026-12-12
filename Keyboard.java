/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public class Keyboard implements Connectable  {
    private final String deviceName;
    private boolean connected;

    public Keyboard(String deviceName) {
        this.deviceName = deviceName;
        this.connected = false;
    }

    @Override
    public void connect() {
        this.connected = true;
        System.out.println(deviceName + " (Keyboard) is connected.");
    }

    @Override
    public void disconnect() {
        this.connected = false;
        System.out.println(deviceName + " (Keyboard) is disconnected.");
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
    

