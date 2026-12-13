package src;
/**
 * The possible outcomes of trying to lend an item.
 * The model returns one of these instead of printing, so only the console talks to the user.
 */
public enum LendResult {
    OK("Loan registered."),
    MEMBER_NOT_FOUND("There is no member with that ID."),
    ITEM_NOT_FOUND("There is no item with that code."),
    ITEM_NOT_AVAILABLE("That item is already on loan."),
    LIMIT_REACHED("This member already has the maximum number of loans.");

    private final String message;

    LendResult(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}