import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Bookshelf myBookshelf = new Bookshelf();
        Scanner scanner = new Scanner(System.in);

        // Pre-populate with some books for demonstration
        myBookshelf.addBook(new Book("The Hobbit", "J.R.R. Tolkien"));
        myBookshelf.addBook(new Book("1984", "George Orwell"));

        while (true) {
            System.out.println("\n--- Digital Bookshelf Menu ---");
            System.out.println("1. Add a new book");
            System.out.println("2. Display all books");
            System.out.println("3. Search by title");
            System.out.println("4. Exit");
            System.out.print("Please enter your choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter the book's title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter the book's author: ");
                    String author = scanner.nextLine();
                    myBookshelf.addBook(new Book(title, author));
                    System.out.println("Book added successfully!");
                    break;
                case 2:
                    myBookshelf.displayBooks();
                    break;
                case 3:
                    System.out.print("Enter search query: ");
                    String query = scanner.nextLine();
                    List<Book> searchResults = myBookshelf.searchByTitle(query);
                    if (searchResults.isEmpty()) {
                        System.out.println("No books found matching your query.");
                    } else {
                        System.out.println("Search results:");
                        for (Book book : searchResults) {
                            System.out.println("- " + book);
                        }
                    }
                    break;
                case 4:
                    System.out.println("Exiting the application. Goodbye!");
                    scanner.close();
                    return; // or System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
