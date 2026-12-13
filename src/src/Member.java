package src;
import java.util.ArrayList;
import java.util.List;

/**
 * A person who can borrow items. A member owns the list of their loans
 * (at most MAX_LOANS at a time) and is the only class that changes it.
 * Two members are equal when they have the same ID.
 */
public class Member {

    public static final int MAX_LOANS = 3;

    private final String id;
    private String name;
    private final List<Loan> loans = new ArrayList<>();

    public Member(String id, String name) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("The ID must not be empty.");
        }
        checkName(name);
        this.id = id.trim().toUpperCase();
        this.name = name.trim();
    }

    private static void checkName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The name must not be empty.");
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        checkName(name);
        this.name = name.trim();
    }

    public boolean canBorrow() {
        return loans.size() < MAX_LOANS;
    }

    public int getLoanCount() {
        return loans.size();
    }

    // Package-private: loans are created by the Library, not by outside code.
    void addLoan(Loan loan) {
        if (loan == null) {
            throw new IllegalArgumentException("The loan must not be empty.");
        }
        if (!canBorrow()) {
            throw new IllegalStateException(name + " already has " + MAX_LOANS + " loans.");
        }
        loans.add(loan);
    }

    /** Removes and returns the loan of this item, or null if the member does not have it. */
    Loan removeLoanOf(Item item) {
        for (Loan loan : loans) {
            if (loan.getItem().equals(item)) {
                loans.remove(loan);
                return loan;
            }
        }
        return null;
    }

    /** A copy of the list: changing it does not change the member. */
    public List<Loan> getLoans() {
        return new ArrayList<>(loans);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Member that = (Member) other;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return id + " " + name + " (" + loans.size() + "/" + MAX_LOANS + " loans)";
    }
}