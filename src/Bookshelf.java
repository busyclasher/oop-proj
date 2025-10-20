import java.util.ArrayList;
import java.util.List;

public class Bookshelf {
    private List<Book> books;

    public Bookshelf() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        this.books.add(book);
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("The bookshelf is empty.");
        } else {
            System.out.println("Books on the bookshelf:");
            for (Book book : books) {
                System.out.println("- " + book);
            }
        }
    }

    public List<Book> searchByTitle(String query) {
        List<Book> results = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(query.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }
}
