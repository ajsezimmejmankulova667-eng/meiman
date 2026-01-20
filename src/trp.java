public class trp {
    public static void main(String[] args) {
        // 1. Создаём объект книги
        Book book = new Book("Война и мир", 1869, "Лев Толстой", 1225);

        // 2. Тестируем все методы
        System.out.println("Тестируем книгу:");
        System.out.println("Название: " + book.getTitle());
        System.out.println("Год: " + book.getReleaseYear());
        System.out.println("Автор: " + book.getAuthor());
        System.out.println("Страниц: " + book.getPages());
        System.out.println();

        System.out.println("Результаты методов:");
        System.out.println("isBig(): " + book.isBig());
        System.out.println("matches('мир'): " + book.matches("мир"));
        System.out.println("matches('война'): " + book.matches("война"));
        System.out.println("matches('Пушкин'): " + book.matches("Пушкин"));
        System.out.println("estimatePrice(): " + book.estimatePrice() + " руб.");
    }
}