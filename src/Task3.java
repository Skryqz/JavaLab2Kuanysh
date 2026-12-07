import java.util.Scanner;

public class Task3 {
    static String status(int value) {
        if (value > 0) return "Положительное";
        if (value < 0) return "Отрицательное";
        return "Ноль";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите первое число: ");
        int a = sc.nextInt();
        System.out.print("Введите второе число: ");
        int b = sc.nextInt();
        System.out.println();
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("--------------------------------");

        int sum = a + b;
        int diff = a - b;
        int mul = a * b;
        System.out.println("Сложение: " + sum + " - " + status(sum));
        System.out.println("Вычитание: " + diff + " - " + status(diff));
        System.out.println("Умножение: " + mul + " - " + status(mul));

        if (b != 0) {
            int div = a / b;
            int mod = a % b;
            System.out.println("Деление: " + div + " - " + status(div));
            System.out.println("Остаток от деления: " + mod + " - " + status(mod));
        } else {
            System.out.println("Деление: невозможно (деление на ноль)");
            System.out.println("Остаток от деления: невозможно (деление на ноль)");
        }
        sc.close();
    }
}
