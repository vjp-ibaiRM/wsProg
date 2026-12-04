/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t05ej21;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T05Ej21 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CuentaClave c=null;
        mostrarMenu(c);
    }
    public static float pedirSaldo(){
        Scanner sc = new Scanner(System.in);
        //creamos el escaner y pedimos el numero
        System.out.println("\nIntroduce el saldo:");
        float c=sc.nextFloat();
        return c;//y lo devolvemos
    }
    public static String pedirClave(){
        Scanner sc = new Scanner(System.in);
        //creamos el escaner y pedimos el numero
        System.out.println("\nIntroduce la clave:");
        String c=sc.nextLine();
        return c;//y lo devolvemos
    }
    public static void mostrarMenu(CuentaClave c){
        int opcion;
        Scanner sc = new Scanner(System.in);
        do {//hacemos el menú con un do-while
            System.out.println("\n--- CAJERO AUTOMATICO ---");
            System.out.println("1.-Crear cuenta vacia.");
            System.out.println("2.-Crear cuenta con saldo inicial.");
            System.out.println("3.-Ingresar dinero.");
            System.out.println("4.-Sacar dinero.");
            System.out.println("5.-Ver saldo.");
            System.out.println("6.-Salir del programa.");
            System.out.println("Elige una opcion:");
            opcion=sc.nextInt();//aquí pedimos el número pal menú
            switch (opcion) {
                case 1:
                    c=new CuentaClave();
                    System.out.println("Cuenta creada con exito.");
                    c.setClave(pedirClave());
                    break;
                case 2:
                    c=new CuentaClave(pedirSaldo(), pedirClave());
                    System.out.println("Cuenta creada con exito.");
                    break;
                case 3:
                    c.ingresar(pedirSaldo());
                    break;
                case 4:
                    c.extraer(pedirSaldo());
                    break;
                case 5:
                    System.out.println(c.toString());
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion!=6);
    }
}
