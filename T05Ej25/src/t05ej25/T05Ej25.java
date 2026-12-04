/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t05ej25;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class T05Ej25 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Introduce los datos del primer servidor:");
        Servidor s1=new Servidor();//creamos el objeto
        s1=asignarServidor(s1);//y lo asignamos con el método
        System.out.println("Introduce los datos del primer portatil:");
        Portatil p1=new Portatil();
        p1=asignarPortatil(p1);
        System.out.println("Introduce los datos del segundo servidor:");
        Servidor s2=new Servidor();
        //s2=asignarServidor(s2);
        System.out.println("Introduce los datos del segundo portatil:");
        Portatil p2=new Portatil();
        //p2=asignarPortatil(p2);
        
        Servidor s3=new Servidor();//estos van por defecto
        Portatil p3=new Portatil();
        
        System.out.println(s1);//y por aquí los motramos
        System.out.println(p1);//como tienen toString
        System.out.println(s2);//no hace falta poner mucho
        System.out.println(p2);
        System.out.println(s3);
        System.out.println(p3);
    }
    public static int pedirInt(String c){
        //aquí solo pedimos int y lo devolvemos
        System.out.println(c);
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        return num;
    }
    public static String pedirString(String c){
        //aquí solo pedimos String y lo devolvemos
        System.out.println(c);
        Scanner sc=new Scanner(System.in);
        String pal=sc.next();
        return pal;
    }
    public static int tamanioMonitor(Servidor s1){
        //en este método pedimos específicamente el tamaño del monitor
        Scanner sc=new Scanner(System.in);
        int tamanio;
        do {//con un do while
            System.out.println("Tamanio del monitor:");
            tamanio=sc.nextInt();//y vemos si es mayor de 14
            if (s1.getTamanioMonitor()<14) {
                System.out.println("Error! Tamanio no valido.");
            }//necesitamos un mínimo de 14
        } while (s1.getTamanioMonitor()<14);
        return tamanio;//y lo devolvemos
    }
    public static int capaciadDiscoDuro(){
        //en este método pedios la capacidad del disco duro
        Scanner sc=new Scanner(System.in);
        int capacidad;
        do {//con un do while
            System.out.println("Capacidad disco duro (multiplo de 5):");
            capacidad=sc.nextInt();
            if (capacidad%5!=0) {//necesitamos un múltiplo de 5
                System.out.println("Error! Capacidad no valida;");
            }//si nos lo da, lo devolvemos
        } while (capacidad%5!=0);
        return capacidad;
    }
    public static void listaProcesadores(){
        //este método es solo para mostrar la lista de procesadores
        System.out.println("Elija un procesador de los siguientes:"
                +"\n1. AMD Ryzen 5 9600X"
                +"\n2. AMD Ryzen 5 8500G"
                +"\n3. Intel Core i3-14100"
                +"\n4. Intel Core i3-14100F"
                +"\n5. AMD Ryzen 7 9700X");
    }
    public static String modeloProcesador(){
        //aquí mostramos los procesadores y que seleccione uno
        Scanner sc=new Scanner(System.in);
        int opcion;
        String procesador="";
        do {//mostramos con la lista
            listaProcesadores();
            opcion=sc.nextInt();
            switch (opcion) {
                case 1://y con switch guardamos
                    procesador="AMD Ryzen 5 9600X";
                    break;
                case 2:
                    procesador="AMD Ryzen 5 8500G";
                    break;
                case 3:
                    procesador="Intel Core i3-14100";
                    break;
                case 4:
                    procesador="Intel Core i3-14100F";
                    break;
                case 5:
                    procesador="AMD Ryzen 7 9700X";
                    break;
                default:
                    System.out.println("Error!");
            }
        } while (procesador==null);
        return procesador;//cuando no esté a null lo devolvemos
    }
    public static Ordenador asignarOrdenador(Ordenador o){
        //este metodo es para asignar los atributos del ordenador
        o.setCantidadDeMemoria(pedirInt("Cantidad de memoria:"));
        o.setRam(pedirInt("Cantidad de RAM:"));
        o.setCapacidadDiscoDuro(capaciadDiscoDuro());//aquí llamamos al de capacidad
        o.setModeloProcesador(modeloProcesador());//y aquí llamamos al de los procesadores
        o.setModeloGrafica(pedirString("Modelo de la grafica:"));
        return o;//y lo devolvemos
    }
    public static Servidor asignarServidor(Servidor s){
        asignarOrdenador(s);//llamamos pa los del ordenador
        //este es pa los atriutos del servidor
        s.setTamanioMonitor(tamanioMonitor(s));//llamamos al del tamaño del monitor
        s.setModeloTeclado(pedirString("Modelo del teclado:"));
        s.setModeloRaton(pedirString("Modelo del raton:"));
        return s;//y lo devolvemos
    }
    public static Portatil asignarPortatil(Portatil p){
        asignarOrdenador(p);//llamamos el del ordenador
        p.setMarca(pedirString("Marca:"));
        p.setTamanioPantalla(pedirInt("Tamanio de la pantalla:"));
        p.setPeso(pedirInt("Peso"));
        return p;//y lo devolvemos
    }
}