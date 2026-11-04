/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4ej19;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T4Ej19 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //guardamos el día con el método
        String dia=pedirDia();
        //comprobamos y mostramos
        comprobarDia(dia);
        
    }
    public static String pedirDia(){
        String dia;//creamos la variable donde guardar el día del usuario
        Scanner entrada = new Scanner(System.in);
        System.out.println("\nLos dias solo se registran sin acentuacion.");
        System.out.println("Introduce un dia de la semana:");
        dia=entrada.nextLine();//lo pedimos y guardamos con escaner
        return dia;//y lo devolvemos
    }
    public static void comprobarDia(String dia){
        switch (dia) {
            case "Lunes", "lunes":
                System.out.println("El Lunes es el primer dia de la semana.");
                break;
            case "Martes", "martes":
                System.out.println("El Martes es el segundo dia de la semana.");
                break;
            case "Miercoles", "miercoles", "Miércoles", "miércoles":
                System.out.println("El Miercoles es el tercer dia de la semana.");
                break;
            case "Jueves", "jueves":
                System.out.println("El Jueves es el cuarto dia de la semana.");
                break;
            case "Viernes", "viernes":
                System.out.println("El Viernes es el quinto dia de la semana.");
                break;
            case "Sabado", "sabado", "Sábado", "sábado":
                System.out.println("El Sabado es el sexto dia de la semana.");
                break;
            case "Domingo", "domingo":
                System.out.println("El Domingo es el septimo dia de la semana.");
                break;
            default:
                System.out.println("Ese dia no coincide.");
        }
    }
}
