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

public class GeneradorIndicador {
    private Random random;

    public GeneradorIndicador() {
        random = new Random();
    }

    
    public double generarPromedio() {
        return 5 + (random.nextDouble() * 5);
    }

    
    public double calcularEscolaridad(int materiasAprobadas) {
        
        int materiasInscritas = ((materiasAprobadas + 4) / 5) * 5;
        return ((double) materiasAprobadas / materiasInscritas) * 100;
    }

    
    public double calcularVelocidad(int materiasAprobadas) {
       
        int creditosObtenidos = materiasAprobadas * 10;
        int materiasInscritas = ((materiasAprobadas + 4) / 5) * 5;
        int creditosEsperados = materiasInscritas * 10;
        return ((double) creditosObtenidos / creditosEsperados)*100;
    }

    
    public double calcularIndicador(int materiasAprobadas) {
        double promedio = generarPromedio();
        double escolaridad = calcularEscolaridad(materiasAprobadas);
        double velocidad = calcularVelocidad(materiasAprobadas);
        return promedio * escolaridad * velocidad;
    }
}
