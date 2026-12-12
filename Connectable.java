/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public interface Connectable {
    void connect();

    void disconnect();
    boolean isConnected ();
    String getDeviceName();

}
