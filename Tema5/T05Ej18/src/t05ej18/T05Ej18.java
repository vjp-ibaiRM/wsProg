/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t05ej18;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T05Ej18 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int opcion=0;
        Numero num1 = new Numero();
        Numero num2 = new Numero();
        //pedirmos los numeros
        num1.setNumero(pedirNumeros());
        num2.setNumero(pedirNumeros());
        //y mostramos el menú
        mostrarMenu(opcion, num1, num2);
    }
    public static int pedirNumeros(){
        Scanner sc = new Scanner(System.in);
        //creamos el escaner y pedimos el numero
        System.out.println("\nIntroduce un numero:");
        int num=sc.nextInt();
        return num;//y lo devolvemos
    }
    public static void mostrarMenu(int opcion, Numero num1, Numero num2){
        Scanner sc = new Scanner(System.in);
        do {//hacemos el menú con un do-while
            System.out.println("\n1.-Sumar los numeros.");
            System.out.println("2.-Restar los numeros.");
            System.out.println("3.-Multiplicar los numeros.");
            System.out.println("4.-Dividir los numeros.");
            System.out.println("5.-Salir del programa.");
            System.out.println("Elige una opcion:");
            opcion=sc.nextInt();//aquí pedimos el número pal menú
            switch (opcion) {
                case 1:
                    sumarNumeros(num1, num2);
                    break;
                case 2:
                    restarNumeros(num1, num2);
                    break;
                case 3:
                    multiplicarNumeros(num1, num2);
                    break;
                case 4:
                    dividirNumeros(num1, num2);
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion!=5);
    }
    public static void sumarNumeros(Numero num1, Numero num2){
        int resultado=num1.getNumero()+num2.getNumero();
        System.out.println("El resultado es: "+resultado);
    }
    public static void restarNumeros(Numero num1, Numero num2){
        int resultado=num1.getNumero()-num2.getNumero();
        System.out.println("El resultado es: "+resultado);
    }
    public static void multiplicarNumeros(Numero num1, Numero num2){
        int resultado=num1.getNumero()*num2.getNumero();
        System.out.println("El resultado es: "+resultado);
    }
    public static void dividirNumeros(Numero num1, Numero num2){
        try {//con este try catch controlamos el caso de división por 0
            int resultado=num1.getNumero()/num2.getNumero();
            System.out.println("El resultado es: "+resultado);
        } catch (ArithmeticException e) {
            System.out.println("No se puede dividir por 0.");
        }
    }
}