/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej17;

/**
 *
 * @author alumno
 */
public class Enunciado {
    //Atributos
    private String pregunta;
    private String respuesta;
    //Constructores
    public Enunciado(){
        this.pregunta="";
        this.respuesta="";
    }
    public Enunciado(String pregunta, String respuesta) {
        this.pregunta = pregunta;
        this.respuesta = respuesta;
    }
    
    //Getters y setters
    public String getPregunta() {
        return pregunta;
    }
    public String getRespuesta() {
        return respuesta;
    }
    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }
    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }
    //Metodos
    //toString

    @Override
    public String toString() {
        return "Enunciado{" + "pregunta=" + pregunta + ", respuesta=" + respuesta + '}';
    }
}
