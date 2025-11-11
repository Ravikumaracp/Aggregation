import java.util.ArrayList;
import java.util.List;

// Main class
public class Main{
    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", "James Gosling");
        Book b2 = new Book("Effective Java", "Joshua Bloch");

        List<Book> bookList = new ArrayList<>();
        bookList.add(b1);
        bookList.add(b2);

        Library library = new Library("City Library", bookList);

        library.showBooks();
    }
}
