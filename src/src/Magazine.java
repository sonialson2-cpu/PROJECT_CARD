package src;
/** A magazine: only 7 days, 0.20 per day late, with no upper limit. */
public class Magazine extends Item {

    private static final int LOAN_DAYS = 7;
    private static final double FEE_PER_DAY = 0.20;

    private final int issueNumber;

    public Magazine(String code, String title, Genre genre, int issueNumber) {
        super(code, title, genre);
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("The issue number must be positive.");
        }
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public int getLoanPeriodDays() {
        return LOAN_DAYS;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        if (daysLate <= 0) {
            return 0;
        }
        return daysLate * FEE_PER_DAY;
    }

    @Override
    public String getTypeName() {
        return "Magazine";
    }

    @Override
    protected String getExtraInfo() {
        return "issue " + issueNumber;
    }
}