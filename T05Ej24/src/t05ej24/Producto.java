/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej24;

/**
 *
 * @author alumno
 */
public class Producto {
    //Atributos
    private String fechaCaducidad;
    private int numeroLote;
    //Constructore
    public Producto(){
        this.fechaCaducidad="";
        this.numeroLote=0;
    }
    public Producto(String fechaCaducidad, int numeroLote){
        this.fechaCaducidad=fechaCaducidad;
        this.numeroLote=numeroLote;
    }
    //Getter y setters
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }
    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }
    public int getNumeroLote() {
        return numeroLote;
    }
    public void setNumeroLote(int numeroLote) {
        this.numeroLote = numeroLote;
    }
    //Metodos
    //toString
    @Override
    public String toString() {
        return "Producto{fechaCaducidad="+fechaCaducidad+", numeroLote="+numeroLote+'}';
    }
}