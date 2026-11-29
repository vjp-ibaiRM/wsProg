/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t05ej15;

/**
 *
 * @author alumno
 */
public class T05Ej15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Direccion d1=new Direccion("Sol", 14, "3B", "Plasencia");
        Direccion d2=new Direccion("Pizarro", 36, "4A", "Plasencia");
        Direccion d3=new Direccion("Zapatero", 22, "1I", "Plasencia");
        
        Empleado e1=new Empleado("Alvaro", 1200, d1);
        Empleado e2=new Empleado("Francisco", 1150, d2);
        Empleado e3=new Empleado("Blanca", 1300, d3);
        
        System.out.println("\nEmpleado 1: "+e1.toString());
        System.out.println("\nEmpleado 2: "+e2.toString());
        System.out.println("\nEmpleado 3: "+e3.toString());
    }
    
}
