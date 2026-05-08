// Book1 – все значения по умолчанию
@Author
class Book1 {}

// Book2 – часть значений по умолчанию, часть пользовательские
@Author(author_name = "George Orwell", book_name = "1984")
class Book2 {}

// Book3 – все значения пользовательские
@Author(
        author_name = "J.R.R. Tolkien",
        book_name = "The Lord of the Rings",
        printing_date = "29.07.1954",
        publishing_house = "Allen & Unwin",
        isbn = "978-0-618-00222-8",
        pages = 1178
)
class Book3 {}

// Класс для чтения аннотаций через рефлексию
public class Task2 {
    public static void main(String[] args) {
        System.out.println("=== Чтение аннотаций @Author ===");
        readAnnotation(Book1.class);
        readAnnotation(Book2.class);
        readAnnotation(Book3.class);
    }

    public static void readAnnotation(Class<?> clazz) {
        if (clazz.isAnnotationPresent(Author.class)) {
            Author author = clazz.getAnnotation(Author.class);
            System.out.println("\nКласс: " + clazz.getSimpleName());
            System.out.println("  Автор: " + author.author_name());
            System.out.println("  Название книги: " + author.book_name());
            System.out.println("  Дата печати: " + author.printing_date());
            System.out.println("  Издательство: " + author.publishing_house());
            System.out.println("  ISBN: " + author.isbn());
            System.out.println("  Количество страниц: " + author.pages());
        } else {
            System.out.println("\nКласс " + clazz.getSimpleName() + " не аннотирован @Author");
        }
    }
}