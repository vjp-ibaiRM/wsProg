/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej05;

/**
 *
 * @author alumno
 */
public class Asignatura {
    //Atributos
    private String nombre;
    private float nota;
    
    //Constructor por defecto
    public Asignatura(){
        this.nombre="";
        this.nota=0;
    }
    //Constructor parametrizado
    public Asignatura(String nombre, float nota){
        this.nombre=nombre;
        this.nota=nota;
    }
    
    //Getters/Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public float getNota() {
        return nota;
    }
    public void setNota(int nota) {
        this.nota = nota;
    }
    
    //Métodos
    //toString
    @Override
    public String toString() {
        return "Nombre:"+nombre+", nota:"+nota;
    }
}
