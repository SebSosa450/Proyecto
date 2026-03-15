/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author sebas
 */
import java.util.Random;

public class GeneradorEdad {
    private Random random;

    public GeneradorEdad() {
        random = new Random();
    }

    
    public int generarEdad(int numeroMaterias) {
        int edad;
        
       
        if (numeroMaterias >= 20 && numeroMaterias <= 25) {
            edad = 19 + random.nextInt(9); 
        } else {
            edad = 18 + random.nextInt(10); 
        }
        
        return edad;
    }
}

