/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4ej13;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T4Ej13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int num;
        do {
            //pedimos numero
            num=pedirNumero();
            //lo comprobamos en el resultado
            mostrarNum(num, comprobarNum(num));
        } while (num<=1);
    }

    public static int pedirNumero(){
        Scanner sc = new Scanner(System.in);
        //creamos el escaner y pedimos el numero
        System.out.println("\nIntroduce el numero:");
        int num=sc.nextInt();
        return num;//y lo devolvemos
    }

    public static boolean comprobarNum(int num){
        boolean valido=false;
        if (num>1) {//si es mayor que 1 nos vale
            valido=true;
        }
        return valido;
    }
    
    public static void mostrarNum(int num, boolean correcta){
        correcta=comprobarNum(num);
        if(correcta==true){
            for (int i = 1; i < num; i++) {
                System.out.println(i);
            }//cuando haga caso le mostramos los números con un for
        }
        if(correcta==false){
            System.out.println("Error!");//le decimos que error
        }
    }
}
