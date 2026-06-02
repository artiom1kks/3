import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int int_num = 0;
        double float_num = 0;
        String string = "";
        boolean bool_val = false;

        // Введення даних з обробкою помилок
        try {
            System.out.println("Введіть дані:");

            System.out.print("Ціле число: ");
            int_num = sc.nextInt();

            System.out.print("Число з плаваючою точкою: ");
            float_num = sc.nextDouble();

            sc.nextLine(); // очистити буфер

            System.out.print("Строка: ");
            string = sc.nextLine();

            System.out.print("Логічне значення (true/false): ");
            String boolInput = sc.nextLine().toLowerCase().trim();
            bool_val = boolInput.equals("true") || boolInput.equals("1") || boolInput.equals("так");

        } catch (InputMismatchException e) {
            System.out.println("❌ Помилка: Введіть коректні дані!");
            System.out.println("   - Ціле число: цифри (наприклад: 42)");
            System.out.println("   - Число з точкою: десяткове число (наприклад: 3.14)");
            System.out.println("   - Логіка: true/false");
            sc.close();
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("ВИВІД ДАНИХ 10 РАЗІВ З РІЗНИМИ ФОРМАТАМИ");
        System.out.println("=".repeat(60) + "\n");

        // 1. Спосіб 1: String.format() (десяткова)
        System.out.println("1. String.format() (десяткова система):");
        System.out.println(String.format("   Ціле: %d, Число: %.2f, Строка: %s, Логіка: %b",
                int_num, float_num, string, bool_val));

        // 2. Спосіб 2: printf (шістнадцяткова)
        System.out.println("\n2. System.out.printf() (шістнадцяткова система):");
        System.out.printf("   Число в hex: %x, Число: %.3f, Строка: '%s', Логіка: %b%n",
                int_num, float_num, string, bool_val);

        // 3. Спосіб 1: String.format() (вісімкова)
        System.out.println("\n3. String.format() (вісімкова система):");
        System.out.println(String.format("   Число в oct: %o, Число: %.1f, Строка: '%s'",
                int_num, float_num, string));

        // 4. printf з нулями
        System.out.println("\n4. printf з нулями на початку:");
        System.out.printf("   Число: %.3f, Ціле: %05d, Строка: %10s%n",
                float_num, int_num, string);

        // 5. String.format() з лівовирівнюванням
        System.out.println("\n5. String.format() (лівовирівнювання строки):");
        System.out.println(String.format("   Число: %.2f, Ціле: %x, Строка: '%-15s'",
                float_num, int_num, string));

        // 6. printf з правовирівнюванням
        System.out.println("\n6. printf (правовирівнювання строки):");
        System.out.printf("   Число: %8.2f, Ціле: %d, Строка: '%20s'%n",
                float_num, int_num, string);

        // 7. Наукова нотація
        System.out.println("\n7. String.format() (наукова нотація для float):");
        System.out.println(String.format("   Число: %e, Ціле: %o, Строка: %-20s, Логіка: %b",
                float_num, int_num, string, bool_val));

        // 8. printf комбінований
        System.out.println("\n8. printf (комбінований формат):");
        System.out.printf("   Число: %.2e, Ціле: %06d, Строка: '%s', Логіка: %b%n",
                float_num, int_num, string, bool_val);

        // 9. String.format() з + (показ знаку)
        System.out.println("\n9. String.format() (зі знаком +):");
        System.out.println(String.format("   Число: %+.2f, Ціле: %+d, Строка: '%s'",
                float_num, int_num, string));

        // 10. Комбінований вивід всіх форматів
        System.out.println("\n10. Комбінований вивід (всі системи числення):");
        System.out.printf("   Ціле (decimal): %d%n" +
                        "   Ціле (hex): %#x%n" +
                        "   Ціле (octal): %#o%n" +
                        "   Ціле (binary): %s%n" +
                        "   Float (4 знаки): %.4f%n" +
                        "   Строка (20 символів): %-20s%n" +
                        "   Логіка: %b%n",
                int_num, int_num, int_num, Integer.toBinaryString(int_num),
                float_num, string, bool_val);

        System.out.println("\n" + "=".repeat(60));
        sc.close();
    }
}