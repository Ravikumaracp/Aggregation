import java.util.List;

public class Library {
    String name;
    List<Book> books;  // Aggregation — Library has Books

    Library(String name, List<Book> books) {
        this.name = name;
        this.books = books;
    }

    void showBooks() {
        for (Book b : books) {
            System.out.println(b.title + " by " + b.author);
        }
    }
}
