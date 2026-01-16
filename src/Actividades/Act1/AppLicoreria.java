package Actividades.Act1;

import java.util.Scanner;

public class AppLicoreria {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Licor L1 = new Licor();

        System.out.print("Crea tu propio Actividades.Act1.Licor: ");

        System.out.println("Qué clase de Actividades.Act1.Licor quieres? ej: Vino, Cerveza, Tequila, Mezcal. Whizky: ");
        String tipolicor = sc.nextLine();
        L1.seccion = tipolicor;

        System.out.println("Cómo se llamará tu Actividades.Act1.Licor? ");
        String nombrelicor = sc.nextLine();
        L1.nombre = nombrelicor;

        System.out.println("Cuánto costará tu Actividades.Act1.Licor? ");
        float preciolicor = Float.parseFloat(sc.nextLine());
        L1.precio = preciolicor;

        System.out.println("Cuántos tendrás en existencia? ");
        int stocklicor = Integer.parseInt(sc.nextLine());
        L1.stock = stocklicor;

        System.out.println("Cuál será tu grado de alcohol (Max 96%)? ");
        String gradolicor = sc.nextLine();
        L1.gradoalcohol = gradolicor;

        L1.mostrarInfo();






    }
}
