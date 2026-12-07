public class Task1 {
    public static void main(String[] args) {
        System.out.println("Java - это интересно!");

        double temperature = 25.5;
        System.out.println("Температура: " + temperature + "°C");

        // Проверка диапазона температуры
        if (temperature >= -50 && temperature <= 50) {
            System.out.println("Температура в допустимом диапазоне (от -50 до 50)");
        } else {
            System.out.println("Температура вне диапазона (от -50 до 50)!");
        }
    }
}
