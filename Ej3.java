import java.util.Scanner;
public class Ej3 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);


        String nombres [] = {"Ana", "Luis", "Marta", "Pedro", "Juan"};

        System.out.println("Ingrese un nombre para buscar");
        String nombre = leer.next();

        boolean existe = false;

        for (int i = 0; i<nombres.length; i++) {
            if (nombres[i].equalsIgnoreCase(nombre)) {
                existe = true;
            }
        }

        if (existe) {
            System.out.println("El nombre se encuentra en el la lista.");
        } else {
            System.out.println(nombre + " no se encuentra en el arreglo.");
        }

    }
}