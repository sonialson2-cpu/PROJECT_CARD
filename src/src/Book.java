package src;
/** A book: 21 days, 0.50 per day late, but never more than 10.00 in total. */
public class Book extends Item {

    private static final int LOAN_DAYS = 21;
    private static final double FEE_PER_DAY = 0.50;
    private static final double MAX_FEE = 10.00;

    private final String author;

    public Book(String code, String title, Genre genre, String author) {
        super(code, title, genre);
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("The author must not be empty.");
        }
        this.author = author.trim();
    }

    public String getAuthor() {
        return author;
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
        return Math.min(daysLate * FEE_PER_DAY, MAX_FEE);
    }

    @Override
    public String getTypeName() {
        return "Book";
    }

    @Override
    protected String getExtraInfo() {
        return "by " + author;
    }
}