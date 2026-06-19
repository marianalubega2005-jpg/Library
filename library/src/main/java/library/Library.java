package library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the collection of books, members, and the loan processing.
 */
public class Library {
    private List<Book> books;
    private List<Member> members;
    private List<Loan> activeLoans; // To track active loans in the library

    /**
     * Constructs a Library with empty collections.
     */
    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.activeLoans = new ArrayList<>();
    }

    /**
     * Adds a book to the library collection.
     *
     * @param book the book to add
     */
    public void addBook(Book book) {
        if (book != null) {
            books.add(book);
            System.out.println("Book added successfully: " + book.getTitle());
        }
    }

    /**
     * Registers a new member with the library.
     *
     * @param member the member to register
     */
    public void registerMember(Member member) {
        if (member != null) {
            members.add(member);
            System.out.println("Member registered successfully: " + member.getName());
        }
    }

    /**
     * Lends a book to a member, enforcing that a book can only be on one active loan.
     *
     * @param isbn     the ISBN of the book to lend
     * @param memberId the ID of the member borrowing the book
     * @return true if the lending operation succeeds, false otherwise
     */
    public boolean lendBook(String isbn, String memberId) {
        Book targetBook = findBookByIsbn(isbn);
        Member targetMember = findMemberById(memberId);

        if (targetBook == null) {
            System.out.println("Lending Rejected: Book with ISBN " + isbn + " not found.");
            return false;
        }
        if (targetMember == null) {
            System.out.println("Lending Rejected: Member with ID " + memberId + " not found.");
            return false;
        }

        // Business Rule: A book may be on at most one active loan at any time.
        if (!targetBook.isAvailable()) {
            System.out.println("Lending Rejected: The book '" + targetBook.getTitle() + "' is already on loan.");
            return false;
        }

        // Create a new loan (default loan period of 14 days)
        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(14);
        Loan loan = new Loan(targetMember, targetBook, borrowDate, dueDate);

        // Update states
        targetBook.setAvailable(false);
        targetMember.addLoan(loan);
        activeLoans.add(loan);

        System.out.println("Lending Successful: '" + targetBook.getTitle() + "' has been lent to " + targetMember.getName() + ". Due date: " + dueDate);
        return true;
    }

    /**
     * Returns a borrowed book, making it available again and clearing the loan.
     *
     * @param isbn the ISBN of the book to return
     * @return true if the return operation succeeds, false otherwise
     */
    public boolean returnBook(String isbn) {
        Book targetBook = findBookByIsbn(isbn);

        if (targetBook == null) {
            System.out.println("Return Rejected: Book with ISBN " + isbn + " not found.");
            return false;
        }

        if (targetBook.isAvailable()) {
            System.out.println("Return Rejected: The book '" + targetBook.getTitle() + "' is already in the library (not on loan).");
            return false;
        }

        // Find the active loan for this book
        Loan targetLoan = null;
        for (Loan loan : activeLoans) {
            if (loan.getBook().getIsbn().equals(isbn)) {
                targetLoan = loan;
                break;
            }
        }

        if (targetLoan != null) {
            // Update states
            targetBook.setAvailable(true);
            targetLoan.getMember().removeLoan(targetLoan);
            activeLoans.remove(targetLoan);
            System.out.println("Return Successful: '" + targetBook.getTitle() + "' has been returned and is now available.");
            return true;
        }

        // Fallback case: Book state was inconsistent
        targetBook.setAvailable(true);
        System.out.println("Return Warning: Book state reset to available, but no active loan was registered.");
        return true;
    }

    /**
     * Searches for books in the library collection that match or contain the given title (case-insensitive).
     *
     * @param title the title query
     * @return a list of matching books
     */
    public List<Book> searchBookByTitle(String title) {
        List<Book> results = new ArrayList<>();
        if (title == null || title.trim().isEmpty()) {
            return results;
        }
        String query = title.toLowerCase();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(query)) {
                results.add(book);
            }
        }
        return results;
    }

    // Helper search methods
    private Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    private Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }

    // Getters for testing/reporting
    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }

    public List<Member> getMembers() {
        return new ArrayList<>(members);
    }

    public List<Loan> getActiveLoans() {
        return new ArrayList<>(activeLoans);
    }

    @Override
    public String toString() {
        return "Library Status:\n" +
                "  Total Books: " + books.size() + "\n" +
                "  Registered Members: " + members.size() + "\n" +
                "  Active Loans: " + activeLoans.size();
    }
}
