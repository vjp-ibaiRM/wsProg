/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4ej24;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T4Ej24 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String nombre=pedirNombre();
        int edad=pedirEdad();
        mayorDeEdad(edad, nombre);
    }
    public static String pedirNombre(){
        Scanner entrada=new Scanner(System.in);
        System.out.println("Introduce tu nombre:");
        String nombre=entrada.nextLine();
        return nombre;
    }
    public static int pedirEdad(){
        Scanner entrada=new Scanner(System.in);
        System.out.println("Introduce tu edad:");
        int edad=entrada.nextInt();
        return edad;
    }
    public static void mayorDeEdad(int edad, String nombre) {
        if(edad>=18){
            System.out.println(nombre + " es mayor de edad.");
        }else{
            System.out.println(nombre + " no es mayor de edad.");
        }
    }
}
