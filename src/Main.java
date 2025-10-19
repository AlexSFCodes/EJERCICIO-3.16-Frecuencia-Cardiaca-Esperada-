import javax.swing.*;
import java.util.Scanner;
import static javax.swing.JOptionPane.showInputDialog;

/**
 * Clase principal que prueba la clase FrecuenciaCardiaca
 */
public class Main {
    public static void main(String[] args) {
        String nombre = showInputDialog("Cual es su nombre?");
        String apellido = showInputDialog("Cual es su apellido?");
        int dia = Integer.parseInt(showInputDialog("Cual es su dia de nacimiento?"));
        int mes = Integer.parseInt(showInputDialog("Cual es su mes de nacimiento?"));
        int anio = Integer.parseInt(showInputDialog("Cual su anio de nacimiento?"));
        /**Instanciacion de la clase*/
        FrecuenciaCardiaca paciente = new FrecuenciaCardiaca(nombre,apellido,dia,mes,anio);
        int edad = paciente.calcularEdad(2025, 10, 20);
        paciente.infoPersonal();
        System.out.println("Edad: " + edad);
        int fMaxima = paciente.calcularFrecuenciaCardiacaMaxima(edad);
        paciente.frecuenciaCardiacaEsperada(fMaxima);
    }
}