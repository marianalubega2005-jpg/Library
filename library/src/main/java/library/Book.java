package library;

/**
 * Represents a book in the library collection.
 */
public class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean available;

    /**
     * Constructor 1: Initializes a Book with ISBN and Title, defaulting author to "Unknown"
     * and setting availability to true.
     *
     * @param isbn  the International Standard Book Number
     * @param title the title of the book
     */
    public Book(String isbn, String title) {
        this(isbn, title, "Unknown");
    }

    /**
     * Constructor 2 (Overload): Initializes a Book with ISBN, Title, and Author,
     * setting availability to true.
     *
     * @param isbn   the International Standard Book Number
     * @param title  the title of the book
     * @param author the author of the book
     */
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true; // Defaulting to available when created
    }

    // Getters and Setters
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Book{" +
                "ISBN='" + isbn + '\'' +
                ", Title='" + title + '\'' +
                ", Author='" + author + '\'' +
                ", Status=" + (available ? "Available" : "On Loan") +
                '}';
    }
}
