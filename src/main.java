import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConversorMoneda conversor = new ConversorMoneda();
        int opcion = 0;

        while (opcion != 7) {
            Conversor.exibirMenu();
            try {
                opcion = Integer.parseInt(scanner.nextLine());

                if (opcion == 7) {
                    System.out.println("\n¡Hasta luego! Gracias por usar el Conversor de Moneda.");
                    break;
                }

                if (opcion < 1 || opcion > 7) {
                    System.out.println("Opción inválida. Por favor, elija entre 1 y 7.");
                    continue;
                }

                System.out.print("\nIngrese el valor a convertir: ");
                double valor = Double.parseDouble(scanner.nextLine());

                String resultado = conversor.convertir(opcion, valor);
                System.out.println(resultado);

            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}