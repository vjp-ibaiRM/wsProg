/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t05ej12;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T05Ej12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Intoduce la longitud de los catetos del triangulo rectangulo:");
        Triangulo t1=new Triangulo(pedirLongitud(), pedirLongitud());
        t1.calcularHipotenusa();
        System.out.println(t1);
    }
    public static double pedirLongitud(){
        Scanner sc = new Scanner(System.in);
        //creamos el escaner y pedimos el numero
        System.out.println("\nIntroduce la longitud:");
        double l=sc.nextDouble();
        return l;//y lo devolvemos
    }
}
