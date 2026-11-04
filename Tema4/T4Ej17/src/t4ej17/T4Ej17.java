/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4ej17;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T4Ej17 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double asciiAleatoria=(Math.random()*(122-97+1)+97);
        char letra=pedirLetra();
        int asciiLetra=(int)letra;
        do {
            letra=pedirLetra();
            posicionLetra(letra, asciiAleatoria);
        } while (asciiLetra!=asciiAleatoria);
    }
    public static char pedirLetra(){
        Scanner entrada = new Scanner(System.in);
        //creamos el escaner y pedimos el numero
        System.out.println("\nIntroduce una letra:");
        char letra=entrada.nextLine().charAt(0);
        return letra;//y lo devolvemos
    }
    private static void charAt(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public static boolean comprobarNum(char letra, double asciiAleatoria){
        boolean valido=false;
        int asciiLetra=(int)letra;
        if (asciiLetra>asciiAleatoria) {//si es mayor que 1 nos vale
            return valido=true;
        }else{//si no, po false y listo
            return valido=false;
        }
    }
    
    public static void posicionLetra(char letra, double asciiAleatoria){
        if (comprobarNum(letra, asciiAleatoria)==true) {
            System.out.println("La letra esta antes.");
        }else{
            System.out.println("La letra esta despues.");
        }
    }
}
