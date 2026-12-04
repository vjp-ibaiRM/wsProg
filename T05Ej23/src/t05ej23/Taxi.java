/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej23;

/**
 *
 * @author alumno
 */
public class Taxi extends Vehiculo{
    //Atributos
    private int numeroLicencia;
    //Constructores
    public Taxi(){
        super();
        this.numeroLicencia=0;
    }
    public Taxi(String matricula, String modelo, int potenciaCV, int numeroLicencia){
        super(matricula, modelo, potenciaCV);
        this.numeroLicencia=numeroLicencia;
    }
    //Getters y setters
    public int getNumeroLicencia() {
        return numeroLicencia;
    }
    public void setNumeroLicencia(int numeroLicencia) {
        this.numeroLicencia = numeroLicencia;
    }
    //Metodos
    //toString
    @Override
    public String toString() {
        return super.toString()+"\nTaxi{numeroLicencia= "+numeroLicencia+'}';
    }
}
