import java.util.Scanner;




public class Main

{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");
        int numero = scanner.nextInt();
        int numeroInvertido = 0;

        while (numero != 0) {
            int digito = numero % 10; // Obtener el último dígito
            numeroInvertido = numeroInvertido * 10 + digito; // Agregar el dígito al número invertido
            numero /= 10; // Eliminar el último dígito del número original
        }

        System.out.println("Número invertido: " + numeroInvertido);
        scanner.close();
    }
}
