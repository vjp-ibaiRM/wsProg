/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej23;

/**
 *
 * @author alumno
 */
public class Autobus extends Vehiculo{
    //Atributos
    private int numeroPlazas;
    //Constructores
    public Autobus(){
        super();
        this.numeroPlazas=0;
    }
    public Autobus(String matricula, String modelo, int potenciaCV, int numeroPlazas){
        super(matricula, modelo, potenciaCV);
        this.numeroPlazas=numeroPlazas;
    }
    //Getters y setters
    public int getNumeroPlazas() {
        return numeroPlazas;
    }
    public void setNumeroPlazas(int numeroPlazas) {
        this.numeroPlazas = numeroPlazas;
    }
    //Metodos
    //toString
    @Override
    public String toString() {
        return super.toString()+"\nAutobus{numeroPlazas= "+numeroPlazas+'}';
    }
}