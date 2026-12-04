/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej25;

/**
 *
 * @author alumno
 */
public class Portatil extends Ordenador{
    //Atributos de la subclase
    private String marca;
    private int tamanioPantalla;
    private int peso;
    //Constructor por defecto
    public Portatil(){
        super();
        this.marca="";
        this.tamanioPantalla=0;
        this.peso=0;
    }
    //Constructor parametrizado
    public Portatil(String marca, int tamanioPantalla, int peso, int cantidadDeMemoria, int ram, int capacidadDiscoDuro, String modeloProcesador, String modeloGrafica, int precio) {
        super(cantidadDeMemoria, ram, capacidadDiscoDuro, modeloProcesador, modeloGrafica, precio);
        this.marca = marca;
        this.tamanioPantalla = tamanioPantalla;
        this.peso = peso;
    }
    //Getters y Setters
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public int getTamanioPantalla() {
        return tamanioPantalla;
    }
    public void setTamanioPantalla(int tamanioPantalla) {
        this.tamanioPantalla = tamanioPantalla;
    }
    public int getPeso() {
        return peso;
    }
    public void setPeso(int peso) {
        this.peso = peso;
    }
    //Métodos
    //toString
    @Override
    public String toString() {
        return super.toString()+" \nPortatil{" 
                +"\nmarca="+marca
                +", \ntamanioPantalla="+tamanioPantalla
                +", \npeso="+peso+'}';
    }
}
