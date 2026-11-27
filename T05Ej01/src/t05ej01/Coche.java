/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej01;

/**
 *
 * @author alumno
 */
public class Coche {
    //Atributos
    private String marca;
    private String modelo;
    private String color;
    private int velocidad;
    private boolean motorEncencido=false;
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
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public int getVelocidad() {
        return velocidad;
    }
    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }
    public boolean isMotorEncencido() {
        return motorEncencido;
    }
    public void setMotorEncencido(boolean motorEncencido) {
        this.motorEncencido = motorEncencido;
    }
    //métodos
    
    //toString
    @Override
    public String toString() {
        return "Coche{" + "marca=" + marca + ", modelo=" + modelo + ", color=" + color + ", velocidad=" + velocidad + ", motorEncencido=" + motorEncencido + '}';
    }
    
}
