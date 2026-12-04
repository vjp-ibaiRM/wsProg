/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej24;

/**
 *
 * @author alumno
 */
public class ProductoFresco extends Producto{
    //Atributos subclase
    private String fechaEnvasado;
    private String paisOrigen;
    //Constructores de la subclase
    public ProductoFresco(){
        super();
        this.fechaEnvasado="";
        this.paisOrigen="";
    }// y en el parametrizado iniciamos también los de la clase padre
    public ProductoFresco(String fechaCaducidad, int numeroLote, String fechaEnvasado, String paisOrigen){
        super(fechaCaducidad, numeroLote);
        this.fechaEnvasado=fechaEnvasado;
        this.paisOrigen=paisOrigen;
    }
    //Getters y setters
    public String getFechaEnvasado() {
        return fechaEnvasado;
    }
    public void setFechaEnvasado(String fechaEnvasado) {
        this.fechaEnvasado = fechaEnvasado;
    }
    public String getPaisOrigen() {
        return paisOrigen;
    }
    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }
    //Metodos
    //toString de la subclase
    @Override
    public String toString() {
        //llamamos al super pa mostrar lo de la clase padre
        return super.toString()+", ProductoFresco{fechaEnvasado="+fechaEnvasado+", paisOrigen="+paisOrigen+'}';
    }
}