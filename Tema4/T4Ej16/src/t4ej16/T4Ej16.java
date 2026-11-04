/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4ej16;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T4Ej16 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //vamos llamando cada método y listo
        calcularRaiz();
        cuboOcho();
        exponencialDos();
        calculoLorgaritmo();
        valorMenor();
        valorAbsoluto();
        redondeoRound();
        calcularSeno();
    }
    public static void calcularRaiz(){
        double num=64, resultado=0;
        resultado=Math.sqrt(num);
        System.out.println("Raiz de "+num+": "+resultado);
    }
    public static void cuboOcho(){
        double num=8, potencia=3, cubo;
        cubo=Math.pow(num, potencia);
        System.out.println("Cubo de "+num+": "+cubo);
    }
    public static void exponencialDos(){
        double num=2, resultado;
        resultado=Math.exp(num);
        System.out.println("Exponencial de "+num+": "+resultado);
    }
    public static void calculoLorgaritmo(){
        double num=2.71828, resultado;
        resultado=Math.log(num);
        System.out.println("Logaritmo de "+num+": "+resultado);
    }
    public static void valorMenor(){
        int menor=0;
        menor=Math.min(2, 3);
        System.out.println("El menor es: "+menor);
    }
    public static void valorAbsoluto(){
        double num=-4.5, valor;
        valor=Math.abs(num);
        System.out.println("El valor absoluto de "+num+" es: "+valor);
    }
    public static void redondeoRound(){
        double num=-4.5, redondeo;
        redondeo=Math.floor(num);
        System.out.println("El valor "+num+" redondeado es: "+redondeo);
    }
    public static void calcularSeno(){
        double num=45, seno;
        seno=Math.sin(num);
        System.out.println("Seno de "+num+": "+seno);
    }
}
