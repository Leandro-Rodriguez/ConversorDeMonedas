import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("   Bienvenido/a al Conversor de Monedas ");
        System.out.println("========================================");
        boolean salir = false;
        while (!salir) {
            System.out.println("\nSelecciona una opción:");
            System.out.println("1. Dólar (USD) → Peso Argentino (ARS)");
            System.out.println("2. Peso Argentino (ARS) → Dólar (USD)");
            System.out.println("3. Dólar (USD) → Real Brasileño (BRL)");
            System.out.println("4. Real Brasileño (BRL) → Dólar (USD)");
            System.out.println("5. Euro (EUR) → Dólar (USD)");
            System.out.println("6. Dólar (USD) → Euro (EUR)");
            System.out.println("7. Salir");

            int opcion = scanner.nextInt();

            if (opcion == 7) {
                salir = true;
                System.out.println("Gracias por usar el conversor. ¡Hasta luego!");
                continue;
            }

            System.out.print("Ingresa el valor que deseas convertir: ");
            double cantidad = scanner.nextDouble();

            double resultado = 0;
            String from = "", to = "";

            switch (opcion) {
                case 1 -> { from = "USD"; to = "ARS"; }
                case 2 -> { from = "ARS"; to = "USD"; }
                case 3 -> { from = "USD"; to = "BRL"; }
                case 4 -> { from = "BRL"; to = "USD"; }
                case 5 -> { from = "EUR"; to = "USD"; }
                case 6 -> { from = "USD"; to = "EUR"; }
                default -> {
                    System.out.println("Opción inválida.");
                    continue;
                }
            }

            try {
                resultado = CurrencyConverter.convert(from, to, cantidad);
                System.out.printf("%.2f %s = %.2f %s\n", cantidad, from, resultado, to);
            } catch (Exception e) {
                System.out.println("Error en la conversión: " + e.getMessage());
            }
        }
        scanner.close();
    }
}