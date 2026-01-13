import java.util.Scanner;

class hmr1 {
    public static void main(String[] args) {
        // Создаем объект Scanner для чтения ввода из консоли
        Scanner scanner = new Scanner(System.in);

        // Выводим сообщение-подсказку
        System.out.println("Введите год в формате yyyy");

        // Читаем введенное целое число
        int year = scanner.nextInt();

        // Реализуем логику проверки по твоим правилам:
        if (year % 400 == 0) {
            // Если делится на 400 без остатка — год точно високосный
            System.out.println("Количество дней 366");
        } else if (year % 100 == 0) {
            // Если не делится на 400, но делится на 100 — год обычный
            System.out.println("Количество дней 365");
        } else if (year % 4 == 0) {
            // Если не делится на 100, но делится на 4 — год високосный
            System.out.println("Количество дней 366");
        } else {
            // Во всех остальных случаях — год обычный
            System.out.println("Количество дней 365");
        }
    }
}