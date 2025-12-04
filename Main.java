public class Main {
    public static void main(String[] args) {
        Author author = new Author("Николай", "Гоголь", 3);
        Book book = new Book("Мертвые души", 2024, author, 352);
        System.out.println(book.isBig());
        System.out.println(book.estimatePrice());
        System.out.println(book.matches("Николай"));
    }
}