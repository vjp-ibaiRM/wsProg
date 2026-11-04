/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4ej26;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T4Ej26 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int numero=pedirNumero();
        if (esPrimo(numero)) {
            System.out.println("El numero "+numero+" es primo.");
        } else {
            System.out.println("El numero "+numero+" no es primo.");
        }
    }
    public static int pedirNumero(){
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce un número entero:");
        int numero=teclado.nextInt();
        return numero;
    }
    public static boolean esPrimo(int numero) {
        if(numero<=1){
            return false;
        }
        for(int i=2; i<numero; i++){
            if(numero%i==0){
                return false;
            }
        }
        return true;
    }
}
