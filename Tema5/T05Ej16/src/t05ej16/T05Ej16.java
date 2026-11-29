/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t05ej16;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T05Ej16 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //creamos los alumnos llamando a los métodos de pedir
        Alumno a1=new Alumno(pedirNombre(), pedirNota());
        Alumno a2=new Alumno(pedirNombre(), pedirNota());
        Alumno a3=new Alumno(pedirNombre(), pedirNota());
        
        mostrarResultados(a1, a2, a3);
    }
    public static String pedirNombre(){
        Scanner entrada=new Scanner(System.in);
        System.out.println("Nombre: ");
        //pedimos el nombre, lo guardamos
        String nombre=entrada.next();
        return nombre;//y lo deevolvemos
    }
    
    public static int pedirNota(){
        Scanner entrada =new Scanner(System.in);
        System.out.println("Nota: ");
        //pedimos la nota, la guardamos
        int nota=entrada.nextInt();
        if (nota<0 || nota>10) {//si no vale avisamos
            System.out.println("ERROR. Nota no valida.");
        }
        return nota;//y la devolvemos
    }
    public static void mostrarResultados(Alumno a1, Alumno a2, Alumno a3){
        //mostramos los resultados con Sout
        System.out.println("Alumno "+a1.getNombre()+"= Nota: "+a1.mostrarNota());
        System.out.println("Alumno "+a2.getNombre()+"= Nota: "+a2.mostrarNota());
        System.out.println("Alumno "+a3.getNombre()+"= Nota: "+a3.mostrarNota());
    }
}
