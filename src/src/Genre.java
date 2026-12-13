package src;

/**
 * The genres of the items in the library.
 * Every constant carries a label (for printing) and a shelf code (where the item is kept).
 */
public enum Genre {
    FICTION("Fiction", "FIC"),
    SCIENCE("Science", "SCI"),
    HISTORY("History", "HIS"),
    CHILDREN("Children", "KID"),
    GAMES("Games", "GAM");

    private final String label;
    private final String shelfCode;

    Genre(String label, String shelfCode) {
        this.label = label;
        this.shelfCode = shelfCode;
    }

    public String getLabel() {
        return label;
    }

    public String getShelfCode() {
        return shelfCode;
    }
}