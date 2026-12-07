public class Task2 {
    public static void main(String[] args) {
        char ch = 'Z';
        System.out.println("Символ: " + ch);

        // ASCII-код в десятичном и шестнадцатеричном формате
        int code = ch;
        System.out.println("ASCII код (десятичный): " + code);
        System.out.println("ASCII код (шестнадцатеричный): 0x" + Integer.toHexString(code).toUpperCase());

        // Преобразование символа в строку
        String str = String.valueOf(ch);
        System.out.println("Строка: \"" + str + "\", длина строки: " + str.length());

        // Увеличиваем код на 1 и получаем новый символ
        char next = (char) (ch + 1);
        System.out.println("Код + 1 = " + (int) next + ", новый символ: " + next);
    }
}
