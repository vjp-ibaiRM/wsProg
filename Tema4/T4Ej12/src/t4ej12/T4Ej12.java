/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4ej12;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T4Ej12 {

    /**
     * @param args the command line arguments
     */
    final static int contraseña=1810;
    public static void main(String[] args) {
        // TODO code application logic here
        int num, intentos=0;//varibales
        do {
            //pedimos el numero y lo guardamos
            num=pedirNumero();
            //y lo comprobamos
            intentos++;
            resultadoNum(num, comprobacionNum(num));
            if (intentos==3) {//si llega a 3 intentos
                System.out.println("Acceso denegado.");//denegamos el acceso
            }
        } while (num!=contraseña && intentos<3);
    }
    
    public static int pedirNumero(){
        Scanner sc = new Scanner(System.in);
        //creamos el escaner y pedimos el numero
        System.out.println("\nContrasenia numerica de 4 digitos.");
        System.out.println("Introduce la contrasenia");
        int num=sc.nextInt();
        return num;//y lo devolvemos
    }
    
    public static boolean comprobacionNum(int num){
        boolean correcta=false;
        if (num==contraseña) {//si es igual a la contraseña le damos acceso
            correcta=true;
        }
        return correcta;
    }
    
    public static void resultadoNum(int num, boolean correcta){
        correcta=comprobacionNum(num);
        if(correcta==true){
            System.out.println("Acceso permitido.");
        }
        if(correcta==false){
            System.out.println("Error!");//le decimos que error
        }
    }
}
