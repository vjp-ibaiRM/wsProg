/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4ej21;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T4Ej21 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // guardamos el primero
        int num1=primerNum();
        //el segundo sabiendo el valor del primero
        int num2=segundoNum(num1);
        //y mostramos el resultado de la suma de los pares
        mostrarPares(num1, num2);
    }
    public static int primerNum(){
        int num1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el primer numero:");
        num1=sc.nextInt();
        return num1;
    }
    public static int segundoNum(int num1){
        int num2=0;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("Introduce el segundo numero:");
            num2=sc.nextInt();
            if (num2<num1) {
                System.out.println("El segundo numero no puede ser menor que el primero.");
                sc.nextLine();
            }
        } while (num2<num1);
        return num2;
    }
    public static void mostrarPares(int num1, int num2){
        int resultado=0;
        for (int i=num1; i<=num2; i++) {
            if (i%2==0) {
                resultado+=i;
            }
        }
        System.out.println("El resultado es:"+resultado);
    }
}
