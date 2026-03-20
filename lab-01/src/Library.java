import java.util.*;

class Book {
    String title;
    String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

public class Library {
    public static void main(String[] args) {
        ArrayList<Book> library = new ArrayList<>();

        library.add(new Book("1984", "Orwell"));
        library.add(new Book("Harry Potter", "Rowling"));

        for (Book b : library) {
            System.out.println(b.title);
        }
    }
}