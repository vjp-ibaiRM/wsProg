/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t05ej05;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T05Ej05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Asignatura progr = new Asignatura("Programacion", pedirNota());
    }
    public static float pedirNota(){
        Scanner sc= new Scanner(System.in);
        float nota=sc.nextFloat();
        return nota;
    }
}
