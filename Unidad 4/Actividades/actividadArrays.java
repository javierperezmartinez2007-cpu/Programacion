import java.util.Scanner;

public class actividadArrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Solicitar cuántos nombres quiere almacenar
        System.out.print("¿Cuántos nombres quieres almacenar? ");
        int cantidad = sc.nextInt();
        sc.nextLine(); 

        // Crear array de String con el tamaño indicado
        String[] nombres = new String[10];

        // Solicitar y almacenar los nombres
        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Introduce el nombre " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();
        }

        // Mostrar primer nombre
        System.out.println("\nPrimer nombre: " + nombres[0]);

        // Mostrar último nombre
        System.out.println("Último nombre: " + nombres[nombres.length - 1]);

        // Mostrar todos los nombres
        System.out.println("\nTodos los nombres almacenados:");
        for (int i = 0; i < nombres.length; i++) {
            System.out.println((i + 1) + ". " + nombres[i]);
        }

        sc.close();
    }
}


