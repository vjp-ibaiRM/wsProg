/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej03;

/**
 *
 * @author alumno
 */
public class Rueda {
    //Atributos
    private String material;
    private int pulgadas;
    //Getters y setters
    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }
    public int getPulgadas() {
        return pulgadas;
    }
    public void setPulgadas(int pulgadas) {
        this.pulgadas = pulgadas;
    }
    //Métodos
    //toString
    @Override
    public String toString() {
        return "Rueda{" + "material=" + material + ", pulgadas=" + pulgadas + '}';
    }
}
