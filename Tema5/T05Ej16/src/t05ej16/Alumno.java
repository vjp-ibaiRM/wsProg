/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej16;

/**
 *
 * @author alumno
 */
public class Alumno {
    //Atributos
    private String nombre;
    private int nota;
    //Constructores
    public Alumno(){
        this.nombre="";
        this.nota=0;
    }
    public Alumno(String nombre, int nota) {
        this.nombre = nombre;
        this.nota = nota;
    }
    
    //Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public int getNota() {
        return nota;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setNota(int nota) {
        this.nota = nota;
    }
    
    //Metodos
    public String mostrarNota(){
        if(nota<=4){
            return "Suspenso.";
        }else if(nota>4 && nota<=6){
            return "Bien.";
        }else if(nota>6 && nota<=8){
            return "Notable.";
        }else{
            return "Sobresaliente.";
        }
    }
    //toString
    @Override
    public String toString() {
        return "Alumno{" + "nombre=" + nombre + ", nota=" + nota + '}';
    }
}
