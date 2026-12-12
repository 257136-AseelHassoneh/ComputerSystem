/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public class CPU {
    private String model;
    private int cores;
    private double clockSpeed;
    private int accumulator;
    private int programCounter;
    
    
    public CPU(){
        this.model="";
        this.cores=0;
        this.accumulator=0;
        this.clockSpeed=0.0;
        this.programCounter=0;
        
        
    }

      public CPU(String model, int cores, double clockSpeed, int accumulator, int programCounter) {
        this.model = model;
        if (cores > 0) {
            this.cores = cores;
        } else {
            this.cores = 1;
        }
        if (clockSpeed > 0) {
            this.clockSpeed = clockSpeed;
        } else {
            this.clockSpeed = 1.0;
        }
        this.accumulator = accumulator;
        this.programCounter = programCounter;
    }


    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getCores() {
        return cores;
    }

    public void setCores(int cores) {
    if (cores > 0) {
        this.cores = cores;
    }
    else
    {
        System.out.println("Not Valid  ");
    }
}


    public double getClockSpeed() {
        return clockSpeed;
    }

    public void setClockSpeed(double clockSpeed) {
    if (clockSpeed > 0) {
        this.clockSpeed = clockSpeed;
    }
    else
    {
        System.out.println("Not Valid ");
    }
}


    public int getAccumulator() {
        return accumulator;
    }

    public void setAccumulator(int accumulator) {
        this.accumulator = accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public void setProgramCounter(int programCounter) {
        if ( programCounter >= 0) {
        this.programCounter= programCounter;
    }
    else
    {
        System.out.println("Not Valid ");
    }
        
    }
    
    
    
       public void resetRegisters() {
        this.accumulator = 0;
        this.programCounter = 0;
    }
       
    

    public void displaySpecs() {
        System.out.println("CPU Model: " + this.model);
        System.out.println("Cores: " + this.cores);
        System.out.println("Clock Speed: " + this.clockSpeed);
        System.out.println("Accumulator: " + this.accumulator);
        System.out.println("Program Counter: " + this.programCounter);
    }
}
