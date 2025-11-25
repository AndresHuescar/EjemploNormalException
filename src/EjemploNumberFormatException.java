import java.util.Scanner;

public class EjemploNumberFormatException {
    // Metodo principal
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Pido al usuario que introduzca un número entero
        System.out.print("Introduce un número entero: ");
        String entrada = sc.nextLine();
        try {
            int numero = Integer.parseInt(entrada);
            System.out.println("El número introducido es: " + numero);
        } catch (NumberFormatException e) {
            // Se ejecuta si la cadena no se puede convertir a entero
            System.out.println("Error: La cadena introducida no es un número válido.");
        }
        sc.close();
    }
}
