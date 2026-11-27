/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej15;

/**
 *
 * @author alumno
 */

public class Empleado {
    //Atributos
    private String nombre;
    private int salario;
    private Direccion direccion;
    //Constructores
    public Empleado() {
        this.nombre="";
        this.salario=0;
        this.direccion=new Direccion();
    }
    public Empleado(String nombre, int salario, Direccion direccion) {
        this.nombre = nombre;
        this.salario = salario;
        this.direccion = direccion;
    }
    
    //Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public int getSalario() {
        return salario;
    }
    public Direccion getDireccion() {
        return direccion;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setSalario(int salario) {
        this.salario = salario;
    }
    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }
    
    //Metodos
    //toString
    @Override
    public String toString() {
        return "\nNombre= "+nombre+", salario= "+salario+", direccion= "+direccion.toString();
    }
}
