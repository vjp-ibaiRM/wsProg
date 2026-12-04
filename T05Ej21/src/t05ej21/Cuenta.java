/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej21;

/**
 *
 * @author alumno
 */
public class Cuenta {
    //Atributos
    private float saldo;
    //Constructores
    public Cuenta(){
        this.saldo=0;
    }
    public Cuenta(float saldo){
        this.saldo=saldo;
    }
    //Getters y setters
    public float getSaldo() {
        return saldo;
    }
    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
    //Metodos
    public void ingresar(float c){
        this.saldo+=c;
    }
    public void extraer(float c){
        this.saldo-=c;
    }
    //Mostrar
    
    //toString
    @Override
    public String toString() {
        return "Cuenta: saldo= "+saldo;
    }
}
