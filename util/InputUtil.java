package refugio.util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner scanner = new Scanner(System.in);

    public static String leerTexto() {
        return scanner.nextLine().trim();
    }

    public static int leerInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("❌ Entrada inválida. Ingrese un número entero: ");
            }
        }
    }
}
