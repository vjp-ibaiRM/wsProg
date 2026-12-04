/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej23;

/**
 *
 * @author alumno
 */
public class Vehiculo {
    //Atributos
    private String matricula;
    private String modelo;
    private int potenciaCV;
    //Constructores
    public Vehiculo(){
        this.matricula="";
        this.modelo="";
        this.potenciaCV=0;
    }
    public Vehiculo(String matricula, String modelo, int potenciaCV){
        this.matricula=matricula;
        this.modelo=modelo;
        this.potenciaCV=potenciaCV;
    }
    //Getters y setters
    public String getMatricula() {
        return matricula;
    }
    public String getModelo() {
        return modelo;
    }
    public int getPotenciaCV() {
        return potenciaCV;
    }
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public void setPotenciaCV(int potenciaCV) {
        this.potenciaCV = potenciaCV;
    }
    //Metodos
    //toString
    @Override
    public String toString() {
        return "\nVehiculo{matricula= "+matricula+", modelo= "+modelo+", potenciaCV= "+potenciaCV+'}';
    }
}
