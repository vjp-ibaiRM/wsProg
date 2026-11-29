/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej18;

/**
 *
 * @author alumno
 */
public class Numero {
    //Atributos
    private int numero;
    //Constructor por defecto
    public Numero(){
        this.numero=0;
    }
    //constructor parametrizado
    public Numero(int numero){
        this.numero=numero;
    }
    //Getter y setter
    public int getNumero() {
        return numero;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }
    //Metodos
    //toString y mostrar
    @Override
    public String toString() {
        return "Numero="+numero;
    }
}