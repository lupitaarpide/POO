public class Franquicia {

    // Atributos
    public String dueño;
    public String tipo;
    public String ciudad;
    public int sucursales;

    // Metodos
    public void mostrarInfo() {
        System.out.print("Dueño de la empresa: " + dueño);
        System.out.println("Tipo: " + tipo);
        System.out.println("Ciudad: " + ciudad);
        System.out.println("Sucursales: " + sucursales);
    }
}
