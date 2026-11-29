/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t05ej03;

/**
 *
 * @author alumno
 */
public class T05Ej03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Rueda r1 = new Rueda();
        Rueda r2 = new Rueda();
        
        r1.setMaterial("Goma");
        r1.setPulgadas(15);
        
        r2.setMaterial("Silicona");
        r2.setPulgadas(20);
        
        Coche c1 = new Coche();
        Coche c2 = new Coche();
        Coche c3 = new Coche();
        
        c1.setMarca("Porsche");
        c1.setModelo("GT");
        c1.setRuedas(r1);
        
        c2.setMarca("Renaut");
        c2.setModelo("Kangoo");
        c2.setRuedas(r1);
        
        c3.setMarca("BMW");
        c3.setModelo("2007");
        c3.setRuedas(r2);
        
        c1.toString();
        c2.toString();
        c3.toString();
    }
    
}
