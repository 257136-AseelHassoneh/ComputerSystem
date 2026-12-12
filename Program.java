/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
import java.util.ArrayList;
import java.util.List;

   
public class Program {

    private String name;
    private List<Instruction> instructions;

    public Program() {
        this.name = "Untitled";
        this.instructions = new ArrayList<>();
    }

    public Program(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            this.name = "Untitled";
        }
        this.instructions = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addInstruction(Instruction instruction) {
        if (instruction != null) {
            instructions.add(instruction);
        }
    }

    public int getSize() {
        return instructions.size();
    }

    public List<Instruction> getInstructions() {
        return instructions;
    }
}
