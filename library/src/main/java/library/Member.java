package library;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a member of the community library.
 */
public class Member {
    private String memberId;
    private String name;
    private List<Loan> loans;

    /**
     * Constructs a Member with the specified ID and name.
     *
     * @param memberId the unique identifier for the member
     * @param name     the name of the member
     */
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.loans = new ArrayList<>();
    }

    // Getters and Setters
    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Loan> getLoans() {
        return new ArrayList<>(loans); // Return a copy to preserve encapsulation
    }

    /**
     * Adds an active loan to the member's record.
     *
     * @param loan the loan to add
     */
    public void addLoan(Loan loan) {
        if (loan != null) {
            this.loans.add(loan);
        }
    }

    /**
     * Removes an active loan from the member's record when a book is returned.
     *
     * @param loan the loan to remove
     */
    public void removeLoan(Loan loan) {
        this.loans.remove(loan);
    }

    @Override
    public String toString() {
        return "Member{" +
                "ID='" + memberId + '\'' +
                ", Name='" + name + '\'' +
                ", Active Loans Count=" + loans.size() +
                '}';
    }
}
