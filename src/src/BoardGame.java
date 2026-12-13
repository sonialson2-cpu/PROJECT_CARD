package src;
/** A board game: 5 days. Being late costs a fixed 2.00 plus 1.00 for every day late. */
public class BoardGame extends Item {

    private static final int LOAN_DAYS = 5;
    private static final double FIXED_FEE = 2.00;
    private static final double FEE_PER_DAY = 1.00;

    private final int minPlayers;
    private final int maxPlayers;

    public BoardGame(String code, String title, Genre genre, int minPlayers, int maxPlayers) {
        super(code, title, genre);
        if (minPlayers <= 0) {
            throw new IllegalArgumentException("The minimum number of players must be positive.");
        }
        if (maxPlayers < minPlayers) {
            throw new IllegalArgumentException("The maximum number of players cannot be smaller than the minimum.");
        }
        this.minPlayers = minPlayers;
        this.maxPlayers = maxPlayers;
    }

    public int getMinPlayers() {
        return minPlayers;
    }

    public int getMaxPlayers() {
        return maxPlayers;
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
        return FIXED_FEE + daysLate * FEE_PER_DAY;
    }

    @Override
    public String getTypeName() {
        return "Board game";
    }

    @Override
    protected String getExtraInfo() {
        return minPlayers + "-" + maxPlayers + " players";
    }
}