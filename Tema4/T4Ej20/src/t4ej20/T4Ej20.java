/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4ej20;

import java.util.Scanner;

/**
 *
 * @author alumno
 */

public class T4Ej20 {
    /**
     * @param args the command line arguments
     */
    public final static String CAPITALESPANIA="Madrid";
    public static final String DESCUBRIOAMERICA="Cristobal Colon";
    public static void main(String[] args) {
        //guardamos la primera respuesta
        String respuesta1=primeraPregunta();
        if (respuesta1==CAPITALESPANIA) {
            System.out.println("Muy bien, respuesta correcta");
        }else{//le decimos si es correcta o no
            System.out.println("No es corresto. La respuesta correcta seria "+CAPITALESPANIA);
        }//en caso de que falle le decimos la respuesta
        //guardamos la segunda respuesta
        String respuesta2=segundaPregunta();
        if (respuesta2==DESCUBRIOAMERICA) {
            System.out.println("Muy bien, respuesta correcta");
        }else{//comprobamos y le decimos el resultado
            System.out.println("No es corresto. La respuesta correcta seria "+DESCUBRIOAMERICA);
        }
    }
    
    public static String primeraPregunta(){
        //en la primera pregunta la mostramos y guardamos la respuesta
        System.out.println("EXAMEN DE CULTURA GENERAL");
        System.out.println("1ªPREGUNTA:¿Cual es la capital de Espania?");
        Scanner  entrada = new Scanner(System.in);
        String respuesta=entrada.nextLine();
        entrada.close();//cerramos el escaner para no filtrar respuestas
        return respuesta;//y la devolvemos
    }
    public static String segundaPregunta(){
        //en la segunda igual, pedimos, guardamos y devolvemos
        System.out.println("2ªPREGUNTA:¿Quien descubrio America?");
        Scanner entrada = new Scanner(System.in);
        String respuesta=entrada.nextLine();
        entrada.close();//y cerramos
        return respuesta;
    }
    public static void calcularNota(String respuesta1, String respuesta2){
        int nota=0;//para calcular la nota un par de if
        if (respuesta1==CAPITALESPANIA) {
            nota=nota+5;
        }//y vamos cambiando el valor de la nota
        if(respuesta2==DESCUBRIOAMERICA){
            nota=nota+5;
        }
        switch (nota) {
            case 0://y con un switch lo mostramos
                System.out.println("Nota de examen: 0");
                break;
            case 5:
                System.out.println("Nota de examen: 5");
                break;
            case 10:
                System.out.println("Nota de examen: 10");
                break;
            default:
                System.out.println("Error!");
        }
    }
}
