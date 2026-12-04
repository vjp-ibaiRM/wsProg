/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t05ej12;

/**
 *
 * @author alumno
 */
public class Triangulo {
    //Atributos
    private double cateto1;
    private double cateto2;
    private double hipotenusa;
    //Constructores
    public Triangulo(){
        this.cateto1=0;
        this.cateto2=0;
        this.hipotenusa=0;
    }
    public Triangulo(double cateto1, double cateto2){
        this.cateto1=cateto1;
        this.cateto2=cateto2;
    }
    //Getters y setters
    public double getCateto1() {
        return cateto1;
    }
    public void setCateto1(double cateto1) {
        this.cateto1 = cateto1;
    }
    public double getCateto2() {
        return cateto2;
    }
    public void setCateto2(double cateto2) {
        this.cateto2 = cateto2;
    }
    public double getHipotenusa(){
        return hipotenusa;
    }
    public void setHipotenusa(double hipotenusa){
        this.hipotenusa=hipotenusa;
    }
    //Metodos
    public void calcularHipotenusa(){
        hipotenusa=Math.sqrt(Math.pow(this.cateto1, 2)+Math.pow(this.cateto2, 2));
        setHipotenusa(hipotenusa);
    }
    //Mostrar
    //toString
    @Override
    public String toString() {
        return "Triangulo{cateto1="+cateto1+", cateto2="+cateto2+", hipotenusa="+hipotenusa+'}';
    }
}
