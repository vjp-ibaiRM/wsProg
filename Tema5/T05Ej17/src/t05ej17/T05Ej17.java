/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t05ej17;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T05Ej17 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Enunciado e1=new Enunciado();
        Enunciado e2=new Enunciado();
        Enunciado e3=new Enunciado();
        Enunciado e4=new Enunciado();
        
        e1.setPregunta("Capital de Japon:");
        e1.setRespuesta("Tokio");
        e2.setPregunta("Conquistador que fue famoso tras la Revolucion Francesa:");
        e2.setRespuesta("Napoleon");
        e3.setPregunta("Como se llama el perimetro de un circulo:");
        e3.setRespuesta("Circunferencia");
        e4.setPregunta("Cual es la mascota de la franquicia Pokemon:");
        e4.setRespuesta("Pikachu");
        
        hacerPreguntas(e1, e2, e3, e4);
    }
    
    public static String recogerRespuesta(){
        String respuesta="";
        Scanner sc= new Scanner(System.in);
        respuesta=sc.nextLine();
        return respuesta;
    }
    public static void hacerPreguntas (Enunciado e1, Enunciado e2, Enunciado e3, Enunciado e4){
        double nota=0;
        String r1, r2, r3, r4;
        do {
            System.out.println("--- EXAMEN DE CULTURILLA GENERAL ---");
            System.out.println(e1.getPregunta());
            r1=recogerRespuesta();
            if (r1.equals(e1.getRespuesta())) {
                nota+=2.5;
            }
            System.out.println(e2.getPregunta());
            r2=recogerRespuesta();
            if (r2.equals(e2.getRespuesta())) {
                nota+=2.5;
            }
            System.out.println(e3.getPregunta());
            r3=recogerRespuesta();
            if (r3.equals(e3.getRespuesta())) {
                nota+=2.5;
            }
            System.out.println(e4.getPregunta());
            r4=recogerRespuesta();
            if (r4.equals(e4.getRespuesta())) {
                nota+=2.5;
            }
            System.out.println("Su nota es: "+nota);
        } while (nota<=0 && nota>=10);
    }
}
