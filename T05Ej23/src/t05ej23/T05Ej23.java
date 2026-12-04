/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t05ej23;

/**
 *
 * @author alumno
 */
public class T05Ej23 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Taxi taxi1 = new Taxi("4702JDK","BMW", 100, 1);
        Autobus abus1=new Autobus("5586DBZ","Citroen",101,50);
        
        Taxi taxi2=new Taxi();
        Autobus abus2=new Autobus();
        
        System.out.println("Taxi 1: "+taxi1);
        System.out.println("Autobus 1: "+abus1);
        System.out.println("Taxi 2: "+taxi2);
        System.out.println("Autobus 2: "+abus2);
    }
}