/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej24;

/**
 *
 * @author alumno
 */
public class ProductoRefrigerado extends Producto{
    //Atributos subclase
    private int codigoSupervision;
    //Constructores de la subclase
    public ProductoRefrigerado(){
        super();
        this.codigoSupervision=0;
    }
    public ProductoRefrigerado(String fechaCaducidad, int numeroLote, int codigoSupervision){
        //hay que inicializar TODOS los atributos, también los heredados
        super(fechaCaducidad, numeroLote);
        this.codigoSupervision=codigoSupervision;
    }
    //Getters y setters
    public int getCodigoSupervision() {
        return codigoSupervision;
    }
    public void setCodigoSupervision(int codigoSupervision) {
        this.codigoSupervision = codigoSupervision;
    }
    //Metodos
    //toString de la subclase
    @Override
    public String toString() {
        //con el super mostramos toda la info
        return super.toString()+", ProductoRefrigerado{codigoSupervision="+codigoSupervision+'}';
    }
}