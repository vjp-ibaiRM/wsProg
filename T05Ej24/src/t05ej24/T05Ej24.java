/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t05ej24;

/**
 *
 * @author alumno
 */
public class T05Ej24 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //creamos los objetos con el constructor parametrizado
        ProductoFresco pf1=new ProductoFresco("2027-01-26",15224,"2026-11-20","Francia");
        ProductoRefrigerado pr1=new ProductoRefrigerado("2027-02-06",22587,25441);
        ProductoCongelado pc1=new ProductoCongelado("2028-03-27",65889,-17);
        
        System.out.println(pf1);//como las clases tienen toString solo lo ponemos
        System.out.println(pr1);//y muestra directamente el toString
        System.out.println(pc1);//que a su vez tiene el super.toString con el de la clase padre
    }
}