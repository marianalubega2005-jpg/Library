package library;

import java.time.LocalDate;

/**
 * Represents a borrowing transaction connecting a single member and a single book.
 */
public class Loan {
    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    /**
     * Constructs a Loan connecting a member and a book.
     *
     * @param member     the member borrowing the book
     * @param book       the book being borrowed
     * @param borrowDate the date the book is borrowed
     * @param dueDate    the date the book is due to be returned
     */
    public Loan(Member member, Book book, LocalDate borrowDate, LocalDate dueDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    // Getters and Setters
    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "MemberName='" + member.getName() + '\'' +
                ", BookTitle='" + book.getTitle() + '\'' +
                ", BorrowDate=" + borrowDate +
                ", DueDate=" + dueDate +
                '}';
    }
}
