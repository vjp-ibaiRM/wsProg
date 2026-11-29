/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej15;

/**
 *
 * @author alumno
 */
public class Direccion {
    //Atributos
    private String calle;
    private int numero;
    private String piso;
    private String ciudad;
    
    //Constructores
    public Direccion(){
        this.calle="";
        this.numero=0;
        this.piso="";
        this.ciudad="";
    }
    public Direccion(String calle, int numero, String piso, String ciudad) {
        this.calle = calle;
        this.numero = numero;
        this.piso = piso;
        this.ciudad = ciudad;
    }
    
    //Getters y setters
    public String getCalle() {
        return calle;
    }
    public int getNumero() {
        return numero;
    }
    public String getPiso() {
        return piso;
    }
    public String getCiudad() {
        return ciudad;
    }
    public void setCalle(String calle) {
        this.calle = calle;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }
    public void setPiso(String piso) {
        this.piso = piso;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    
    //Metodos
    //toString
    @Override
    public String toString() {
        return "\nDireccion:"+"calle= "+calle +", numero= "+numero+", piso= "+piso+", ciudad= "+ciudad + '.';
    }
}
