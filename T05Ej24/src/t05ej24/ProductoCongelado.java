/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej24;

/**
 *
 * @author alumno
 */
public class ProductoCongelado extends Producto{
    //Atributos subclase
    private int temperaturaRecomendada;
    //Constructores de la subclase
    public ProductoCongelado(){
        //con este super llamamos al constructor po defecto de la clase padre
        super();
        this.temperaturaRecomendada=0;
    }
    public ProductoCongelado(String fechaCaducidad, int numeroLote, int temperaturaRecomendada){
        super(fechaCaducidad, numeroLote);
        this.temperaturaRecomendada=temperaturaRecomendada;
    }
    //Getters y setters
    public int getTemperaturaRecomendada() {
        return temperaturaRecomendada;
    }
    public void setTemperaturaRecomendada(int temperaturaRecomendada) {
        this.temperaturaRecomendada = temperaturaRecomendada;
    }
    //Métodos
    //toString de la subclase
    @Override
    public String toString() {
        return super.toString()+", ProductoCongelado{temperaturaRecomendada="+temperaturaRecomendada+'}';
    }
}