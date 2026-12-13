package src;
/**
 * Something the library can lend. Abstract: you can only create a Book, a Magazine or a BoardGame.
 * Each subclass decides its own loan period, its own late fee and its own extra information.
 * Two items are equal when they have the same code.
 */
public abstract class Item {

    private final String code;
    private final String title;
    private final Genre genre;
    private boolean available = true;

    protected Item(String code, String title, Genre genre) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("The code must not be empty.");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("The title must not be empty.");
        }
        if (genre == null) {
            throw new IllegalArgumentException("The genre must not be empty.");
        }
        this.code = code.trim().toUpperCase();
        this.title = title.trim();
        this.genre = genre;
    }

    // ---- what every subclass must do in its own way ----

    /** Number of days the item may be kept. */
    public abstract int getLoanPeriodDays();

    /** The fee for returning the item daysLate days after the due day. */
    public abstract double calculateLateFee(int daysLate);

    /** "Book", "Magazine" or "Board game". */
    public abstract String getTypeName();

    /** Extra information that only this kind of item has (author, issue number, players...). */
    protected abstract String getExtraInfo();

    // ---- what every item does the same way ----

    public String describe() {
        String status = available ? "available" : "on loan";
        return String.format("%-10s %-6s %-28s %-9s shelf %-4s %-10s %s",
                getTypeName(), code, title, genre.getLabel(), genre.getShelfCode(), status, getExtraInfo());
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public Genre getGenre() {
        return genre;
    }

    public boolean isAvailable() {
        return available;
    }

    // Package-private: only the Library may change availability, through lend and takeBack.
    void markBorrowed() {
        if (!available) {
            throw new IllegalStateException("Item " + code + " is already on loan.");
        }
        available = false;
    }

    void markReturned() {
        available = true;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Item that = (Item) other;
        return code.equals(that.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }

    @Override
    public String toString() {
        return getTypeName() + " " + code + " \"" + title + "\"";
    }
}