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
        //la variable de numero la guardamos con el metodo de pedriNumero
        int numero=pedirNumero();
        //y luego llamamos al metodo booleano dandole el numero
        comprobarNum(numero);
    }
    
    public static int pedirNumero(){
        Scanner entrada=new Scanner(System.in);
        System.out.println("Introduce un numero entero:");
        int numero=entrada.nextInt();
        return numero;//aquí pedimos y guardamos el numero
    }
    public static boolean esPrimo(int numero) {
        if(numero<=1){//aquí evaluamos si es primo, no nos valen menores de uno
            return false;
        }//con un for vamos comprobando los divisores
        for(int i=2; i<numero; i++){
            if(numero%i==0){
                return false;
            }//si sale alguno le tiramos false
        }
        return true;//si no salen divisores es true
    }
    public static void comprobarNum(int numero){
        if(esPrimo(numero)){//y aqui mostramos junto con el valor del boolean
            System.out.println("El numero "+numero+" es primo.");
        }else{
            System.out.println("El numero "+numero+" no es primo.");
        }
    }
}
