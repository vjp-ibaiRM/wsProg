/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej21;

/**
 *
 * @author alumno
 */
public class CuentaClave extends Cuenta{
    //Atributo de la subclase
    private String clave;
    //Constructores
    public CuentaClave() {
        super();
        this.clave="";
    }
    public CuentaClave(float saldo, String clave) {
        super(saldo);
        this.clave = clave;
    }
    //Getters y setters
    public String getClave() {
        return clave;
    }
    public void setClave(String clave) {
        this.clave = clave;
    }
    //Metodos de la subclase
    @Override
    public void extraer(float c){
        if (getSaldo()>=0) {
            setSaldo(getSaldo()-c);
            //super.extraer(c);
        }
    }
    //toString de la subclase
    @Override
    public String toString() {
        return super.toString()+"CuentaClave= "+clave;
    }
}
