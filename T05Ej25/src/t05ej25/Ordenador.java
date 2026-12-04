/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej25;

/**
 *
 * @author alumno
 */
public class Ordenador {
    //Atributos
    private int cantidadDeMemoria;
    private int ram;
    private int capacidadDiscoDuro;
    private String modeloProcesador;
    private String modeloGrafica;
    private int precio;
    //Constructor por defecto
    public Ordenador() {
        this.cantidadDeMemoria=0;
        this.ram=0;
        this.capacidadDiscoDuro=0;
        this.modeloProcesador="";
        this.modeloGrafica="";
        this.precio=0;
    }
    //Constructor parametrizado
    public Ordenador(int cantidadDeMemoria, int ram, int capacidadDiscoDuro, String modeloProcesador, String modeloGrafica, int precio) {
        this.cantidadDeMemoria = cantidadDeMemoria;
        this.ram = ram;
        this.capacidadDiscoDuro = capacidadDiscoDuro;
        this.modeloProcesador = modeloProcesador;
        this.modeloGrafica = modeloGrafica;
        this.precio = precio;
    }
    //Getters y setters
    public int getCantidadDeMemoria() {
        return cantidadDeMemoria;
    }
    public void setCantidadDeMemoria(int cantidadDeMemoria) {
        this.cantidadDeMemoria = cantidadDeMemoria;
    }
    public int getRam() {
        return ram;
    }
    public void setRam(int ram) {
        this.ram = ram;
    }
    public int getCapacidadDiscoDuro() {
        return capacidadDiscoDuro;
    }
    public void setCapacidadDiscoDuro(int capacidadDiscoDuro) {
        this.capacidadDiscoDuro = capacidadDiscoDuro;
    }
    public String getModeloProcesador() {
        return modeloProcesador;
    }
    public void setModeloProcesador(String modeloProcesador) {
        this.modeloProcesador = modeloProcesador;
    }
    public String getModeloGrafica() {
        return modeloGrafica;
    }
    public void setModeloGrafica(String modeloGrafica) {
        this.modeloGrafica = modeloGrafica;
    }
    public int getPrecio() {
        return precio;
    }
    public void setPrecio(int precio) {
        this.precio = precio;
    }
    //Métodos
    //toString
    @Override
    public String toString() {
        return "Ordenador{"
                + "cantidadDeMemoria="+cantidadDeMemoria
                +", ram="+ram 
                +", capacidadDiscoDuro="+capacidadDiscoDuro 
                +", modeloProcesador="+modeloProcesador
                +", modeloGrafica="+modeloGrafica
                +", precio="+precio+'}';
    }
}
