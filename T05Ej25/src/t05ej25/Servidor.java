/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej25;

/**
 *
 * @author alumno
 */
public class Servidor extends Ordenador{
    //Atributos de la subclase
    private int tamanioMonitor;
    private String modeloTeclado;
    private String modeloRaton;
    //Constructor por defecto
    public Servidor() {
        super();
        this.tamanioMonitor=0;
        this.modeloTeclado="";
        this.modeloRaton="";
    }
    //Constructor parametrizado
    public Servidor(int tamanioMonitor, String modeloTeclado, String modeloRaton, int cantidadDeMemoria, int ram, int capacidadDiscoDuro, String modeloProcesador, String modeloGrafica, int precio) {
        super(cantidadDeMemoria, ram, capacidadDiscoDuro, modeloProcesador, modeloGrafica, precio);
        this.tamanioMonitor = tamanioMonitor;
        this.modeloTeclado = modeloTeclado;
        this.modeloRaton = modeloRaton;
    }
    //Getters y setters
    public int getTamanioMonitor() {
        return tamanioMonitor;
    }
    public void setTamanioMonitor(int tamanioMonitor) {
        this.tamanioMonitor = tamanioMonitor;
    }
    public String getModeloTeclado() {
        return modeloTeclado;
    }
    public void setModeloTeclado(String modeloTeclado) {
        this.modeloTeclado = modeloTeclado;
    }
    public String getModeloRaton() {
        return modeloRaton;
    }
    public void setModeloRaton(String modeloRaton) {
        this.modeloRaton = modeloRaton;
    }
    //Métodos
    //toString de la subcclase
    @Override
    public String toString() {
        return super.toString()+" \nServidor{" 
                +"\ntamanioMonitor="+tamanioMonitor
                +", \nmodeloTeclado="+modeloTeclado
                +", \nmodeloRaton="+modeloRaton+'}';
    }
}
