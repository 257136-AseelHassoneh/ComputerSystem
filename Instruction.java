/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public class Instruction {
    private int opcode;
    private int operand;

    public Instruction(int opcode, int operand) {
      
         this.opcode = opcode;
        this.operand = operand;
    }

    public int getOpcode() {
        return opcode;
    }

    public int getOperand() {
        return operand;
    }

    @Override
    public String toString() {
        return opcode + " " + operand;
    }
}
    

