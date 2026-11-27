/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenfestivalmusica;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class ExamenFestivalMusica {

    /**
     * @param args the command line arguments
     */
    static Scanner entrada=new Scanner(System.in);
    public static void main(String[] args) {
        // TODO code application logic here
        crearMenu();//aquí solo llamamos al método que crea el menú
    }
    
    public static void mostrarMenu(){//aquí solo mostramos el menú del programa
        System.out.println("\n===FESTIVAL DE MUSICA===");
        System.out.println("1. Distribuir asistentes.");
        System.out.println("2. Organizar horarios.");
        System.out.println("3. Cacular superficie del escenario.");
        System.out.println("4. Salir.");
    }
    public static int pedirOpcion(){
        int opcion=0;//este es el metodo específico para pedir numeros, opciones, etc.
        try {//metemos aquí el try catch y así comprobamos que no meta letras cada vez que llamemos al método
            opcion=entrada.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Error! Opcion no valida.");
            entrada.next();
        }//y un return
        return opcion;
    }
    
    public static void crearMenu(){
        int opcion=0;//aquí ya empezamos a estructurar el proyecto
        do {            
            mostrarMenu();
            System.out.println("Introduzca su opcion:");
            opcion=pedirOpcion();//pedimos la opcion y lo guardamos con el metodo
            switch (opcion) {//el cuál ya controla la excepción por sí solo
                case 1://vamos llamando a cada método pa que haga su trabajo
                    distribuirAsistentes();
                    break;
                case 2:
                    organizarHorarios();
                    break;
                case 3:
                    areaEscenarioCicular();
                    break;
                case 4://si pulsa el 4 se sale
                    System.out.println("Saliendo del programa . . .");
                    break;
                default://si mete otra cosa no nos vale
                    System.out.println("Opcion no valida.");
            }
        } while (opcion!=4);
    }
    
    public static void distribuirAsistentes(){
        System.out.println("Numero total de asistentes: ");
        int num=pedirOpcion(), i=2;//aquí volvemos a pedir el numero
        boolean valido=false;
        while (!valido) {//gestionamos el bucle con un boolean
            for (i=2; i<num; i++) {//y con el for nos movemos
                if (num%i==0) {//si sale un divisor lo mostramos
                    System.out.println("Los grupos seran de "+i+" asistentes.");
                    valido=true;//y cambiamos el booleano
                    break;//pero aún así no sale del bucle porque sigue atrapado en el for
                }//por lo menos hasta que termine, así que he metido el break en el if
            }
            if(valido==false){
                System.out.println("Los asistentes no se pueden agrupar de manera equitativa.");
                break;//y aquí tengo que meter otro break porque si no hacemos un bucle infinito
            }
        }
    }
    
    public static void organizarHorarios(){
        System.out.println("Introduce la duracion de las actuaciones.");
        System.out.println("Duracion de la primera actuacion:");
        int num1=pedirOpcion();//aquí vamos pidiendo los numeros
        System.out.println("Duracion de la segunda actuacion:");
        int num2=pedirOpcion();//con el metodo de pedir
        System.out.println("Duracion de la tercera actuacion:");
        int num3=pedirOpcion();//y los guardamos
        int aux;//la variable aux es para el metodo de la burbuja
        //pero como no recuerdo como hacerlo correctamente voy a hacerlo en ifs
        if (num1<num2 && num1<num3 && num2<num3) {
            if (num1<num2 && num1<num3 && num2>num3) {
                System.out.println(num1+" - "+num3+" - "+num2);
            }else{
                System.out.println(num1+" - "+num2+" - "+num3);
            }
        }
        if (num2<num1 && num2<num3 && num1<num3) {
            if (num2<num1 && num2<num3 && num1>num3) {
                System.out.println(num2+" - "+num3+" - "+num1);
            }else{
                System.out.println(num2+" - "+num1+" - "+num3);
            }
        }
        if (num3<num1 && num3<num2 && num1<num2) {
            if (num3<num1 && num3<num2 && num1>num2) {
                System.out.println(num3+" - "+num2+" - "+num1);
            }else{
                System.out.println(num3+" - "+num1+" - "+num2);
            }
        }
    }
    
    public static void areaEscenarioCicular(){
        System.out.println("Introduce el radio del escenario circular:");
        int radio=pedirOpcion();//aquí pedimos el radio, que lo pasamos al metodo
        double resultado=calcularSuperficie(radio);//nos devuelve el area
        System.out.println("El area del escenario es de: "+resultado);//y lo mostramos
    }
    public static double calcularSuperficie(int radio){
        double area=Math.PI*Math.pow(radio, 2);//aqui le damos el radio
        return area;//pa que devuelva el resultado de la operacion
    }
}
