package library;

import java.util.List;

/**
 * Driver class demonstrating the Library Management System operations.
 */
public class LibraryDemo {
    public static void main(String[] args) {
        System.out.println("=== COMMUNITY LIBRARY SYSTEM DEMONSTRATION ===\n");

        // 1. Create a Library instance
        Library library = new Library();

        // 2. Create at least three books
        Book book1 = new Book("978-0134685991", "Effective Java", "Joshua Bloch");
        Book book2 = new Book("978-0132350884", "Clean Code", "Robert C. Martin");
        Book book3 = new Book("978-0201633610", "Design Patterns", "Erich Gamma");

        // 3. Create at least two members
        Member member1 = new Member("M001", "Alice Smith");
        Member member2 = new Member("M002", "Bob Johnson");

        // 4. Add books and register members
        System.out.println("--- Registering Books and Members ---");
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.registerMember(member1);
        library.registerMember(member2);
        System.out.println();

        // 5. Print the initial state of the library
        System.out.println("--- Initial Library State ---");
        System.out.println(library);
        System.out.println("\nAll Books in Collection:");
        for (Book b : library.getBooks()) {
            System.out.println("  " + b);
        }
        System.out.println();

        // 6. Perform lend/return operations
        System.out.println("--- Performing Lending Operations ---");
        // Alice borrows "Effective Java" (Should succeed)
        library.lendBook("978-0134685991", "M001");

        // Bob borrows "Clean Code" (Should succeed)
        library.lendBook("978-0132350884", "M002");

        // Bob attempts to borrow "Effective Java" as well (Should be rejected, since it's already on loan)
        System.out.println("\n[Testing Rejection Case]");
        library.lendBook("978-0134685991", "M002");
        System.out.println();

        // 7. Search for a book by title
        System.out.println("--- Testing Search Functionality ---");
        String searchTitle = "Java";
        System.out.println("Searching for books containing '" + searchTitle + "':");
        List<Book> searchResults = library.searchBookByTitle(searchTitle);
        for (Book b : searchResults) {
            System.out.println("  Found: " + b);
        }
        System.out.println();

        // 8. Return a book
        System.out.println("--- Performing Return Operations ---");
        // Alice returns "Effective Java" (Should succeed)
        library.returnBook("978-0134685991");

        // Bob now borrows "Effective Java" (Should succeed now that it's returned)
        System.out.println("\n[Retrying Lending After Return]");
        library.lendBook("978-0134685991", "M002");
        System.out.println();

        // 9. Print the final state of the library
        System.out.println("--- Final Library State ---");
        System.out.println(library);
        System.out.println("\nAll Books in Collection (Final Status):");
        for (Book b : library.getBooks()) {
            System.out.println("  " + b);
        }
        System.out.println("\nAll Members (Final Status):");
        for (Member m : library.getMembers()) {
            System.out.println("  " + m);
            // Check member's active loans
            for (Loan l : m.getLoans()) {
                System.out.println("    Active Loan: " + l);
            }
        }
        System.out.println("\n==============================================");
    }
}
