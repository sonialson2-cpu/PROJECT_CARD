package src;

import java.util.ArrayList;
import java.util.List;

/**
 * The library. It owns the list of items and the list of members, never hands those lists out,
 * and does the work on them: adding, finding, lending, taking back and finding overdue loans.
 * It also keeps the current day, which moves forward when the user asks.
 */
public class Library {

    private final String name;
    private final List<Item> items = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    private int today = 0;

    public Library(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The library needs a name.");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public int getToday() {
        return today;
    }

    public void advanceDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("The number of days must be positive.");
        }
        today += days;
    }

    // ---- items and members ----

    /** Adds the item. Returns false if an item with the same code already exists. */
    public boolean addItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("The item must not be empty.");
        }
        if (items.contains(item)) {   // uses Item.equals (same code)
            return false;
        }
        items.add(item);
        return true;
    }

    /** Adds the member. Returns false if a member with the same ID already exists. */
    public boolean addMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("The member must not be empty.");
        }
        if (members.contains(member)) {   // uses Member.equals (same ID)
            return false;
        }
        members.add(member);
        return true;
    }

    public Item findItem(String code) {
        if (code == null) {
            return null;
        }
        String wanted = code.trim().toUpperCase();
        for (Item item : items) {
            if (item.getCode().equals(wanted)) {
                return item;
            }
        }
        return null;
    }

    public Member findMember(String id) {
        if (id == null) {
            return null;
        }
        String wanted = id.trim().toUpperCase();
        for (Member member : members) {
            if (member.getId().equals(wanted)) {
                return member;
            }
        }
        return null;
    }

    public List<Item> getItems() {
        return new ArrayList<>(items);
    }

    public List<Member> getMembers() {
        return new ArrayList<>(members);
    }

    // ---- lending ----

    public LendResult lend(String memberId, String itemCode) {
        Member member = findMember(memberId);
        if (member == null) {
            return LendResult.MEMBER_NOT_FOUND;
        }
        Item item = findItem(itemCode);
        if (item == null) {
            return LendResult.ITEM_NOT_FOUND;
        }
        if (!item.isAvailable()) {
            return LendResult.ITEM_NOT_AVAILABLE;
        }
        if (!member.canBorrow()) {
            return LendResult.LIMIT_REACHED;
        }
        item.markBorrowed();
        member.addLoan(new Loan(item, member, today));
        return LendResult.OK;
    }

    /** Takes the item back. Returns the finished loan, or null if the item was not on loan. */
    public Loan takeBack(String itemCode) {
        Item item = findItem(itemCode);
        if (item == null || item.isAvailable()) {
            return null;
        }
        for (Member member : members) {
            Loan loan = member.removeLoanOf(item);
            if (loan != null) {
                item.markReturned();
                return loan;
            }
        }
        return null;
    }

    /** All loans that are past their due day today. */
    public List<Loan> getOverdueLoans() {
        List<Loan> overdue = new ArrayList<>();
        for (Member member : members) {
            for (Loan loan : member.getLoans()) {
                if (loan.isOverdue(today)) {
                    overdue.add(loan);
                }
            }
        }
        return overdue;
    }
}