package src;
/**
 * One item borrowed by one member on a given day.
 * The days are simple numbers (day 0, day 1, ...); real dates come in Sprint 2.
 */
public class Loan {

    private final Item item;
    private final Member member;
    private final int dayBorrowed;

    public Loan(Item item, Member member, int dayBorrowed) {
        if (item == null || member == null) {
            throw new IllegalArgumentException("A loan needs an item and a member.");
        }
        if (dayBorrowed < 0) {
            throw new IllegalArgumentException("The day cannot be negative.");
        }
        this.item = item;
        this.member = member;
        this.dayBorrowed = dayBorrowed;
    }

    public Item getItem() {
        return item;
    }

    public Member getMember() {
        return member;
    }

    public int getDayBorrowed() {
        return dayBorrowed;
    }

    /** The last day the item may be kept without a fee. */
    public int getDueDay() {
        return dayBorrowed + item.getLoanPeriodDays();
    }

    public int getDaysLate(int today) {
        return Math.max(0, today - getDueDay());
    }

    public boolean isOverdue(int today) {
        return getDaysLate(today) > 0;
    }

    /** The item itself knows how its late fee is worked out. */
    public double getLateFee(int today) {
        return item.calculateLateFee(getDaysLate(today));
    }

    @Override
    public String toString() {
        return item + " borrowed by " + member.getName() + " on day " + dayBorrowed
                + ", due day " + getDueDay();
    }
}
