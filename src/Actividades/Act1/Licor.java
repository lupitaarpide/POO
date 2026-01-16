package Actividades.Act1;

public class Licor {

    //Atributos
    public String seccion;
    public String nombre;
    public float precio;
    public int stock;
    public String gradoalcohol;

    //Metodos
    public void mostrarInfo() {
        System.out.println("Seccion: " + seccion);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio + "$");
        System.out.println("Stock: " + stock);
        System.out.println("Grado de alcohol: " + gradoalcohol +  "%");

    }
}
