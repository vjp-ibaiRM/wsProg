/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej03;

/**
 *
 * @author alumno
 */
public class Coche {
    //Atributos
    private String marca;
    private String modelo;
    private Rueda ruedas;
    //Getters y setters
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public Rueda getRuedas() {
        return ruedas;
    }
    public void setRuedas(Rueda ruedas) {
        this.ruedas = ruedas;
    }
    //Métodos
    //toString
    @Override
    public String toString() {
        return "Coche{" + "marca=" + marca + ", modelo=" + modelo + ", ruedas=" + ruedas.toString() + '}';
    }
}
