/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4ej14;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T4Ej14 {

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
            resultadoNum(num, comprobarNum(num));
        } while (num<=1);
    }
    
    public static int pedirNumero(){
        Scanner sc = new Scanner(System.in);
        //creamos el escaner y pedimos el numero
        System.out.println("\nIntroduce un numero:");
        int num=sc.nextInt();
        return num;//y lo devolvemos
    }
    
    public static boolean comprobarNum(int num){
        boolean valido=false;
        if (num>0) {//si es mayor que 1 nos vale
            return valido=true;
        }else{//si no, po false y listo
            return valido=false;
        }
    }
    
    public static void resultadoNum(int num, boolean correcta){
        correcta=comprobarNum(num);
        int contador=0;
        if(correcta==true){
            for (int i=1; i<=num; i++) {
                if (i%3==0) {//si es multiplo de 3
                    System.out.println(i);//lo mostramos
                    contador++;//y sumamos 1 a contador
                }//el if pa ver si i es multiplo de 3, en ese caso lo muestra
            }
            System.out.println("El numero total de multiplos de 3 es:"+contador);
        }
        if(correcta==false){
            System.out.println("Error!");//le decimos que error
        }
    }
}
