// Impote de la libreria Scanner
import java.util.Scanner;
// Clase Main con el metodo main para ejecutar el codigo
public class Main {
    public static void main(String[] args) {
        // Se pregunta al usuario un numero
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el numero:");
        String input = sc.nextLine();
        // Se comprueba y se prueba el NumberFormatException
        try {
            int numero = Integer.parseInt(input);
            System.out.println("El numero introducido: " + numero);
        }catch(NumberFormatException e){
            //se lanza el mensaje de error
            System.out.println("Error: " + e.getMessage());
        }
    }
}