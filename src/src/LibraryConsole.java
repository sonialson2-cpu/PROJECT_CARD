package src;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * The only class that reads input and prints. It asks the user, calls the Library,
 * and reports what happened. It contains no library rules.
 */
public class LibraryConsole {

    private final Library library;
    private final Scanner scanner = new Scanner(System.in);

    public LibraryConsole(Library library) {
        this.library = library;
    }

    public void run() {
        System.out.println("Welcome to " + library.getName());
        boolean running = true;
        try {
            while (running) {
                printMenu();
                String choice = readLine("Your choice: ").trim();
                switch (choice) {
                    case "1":
                        showCatalogue();
                        break;
                    case "2":
                        addItem();
                        break;
                    case "3":
                        registerMember();
                        break;
                    case "4":
                        lendItem();
                        break;
                    case "5":
                        takeBackItem();
                        break;
                    case "6":
                        listOverdue();
                        break;
                    case "7":
                        showMemberLoans();
                        break;
                    case "8":
                        advanceDays();
                        break;
                    case "9":
                        listMembers();
                        break;
                    case "0":
                        running = false;
                        break;
                    default:
                        System.out.println("Please choose a number from the menu.");
                }
            }
        } catch (NoSuchElementException e) {
            // the input ended (for example Ctrl+D): leave quietly
            System.out.println();
        }
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== " + library.getName() + " - day " + library.getToday() + " ===");
        System.out.println("1. Show the catalogue");
        System.out.println("2. Add an item");
        System.out.println("3. Register a member");
        System.out.println("4. Lend an item");
        System.out.println("5. Take an item back");
        System.out.println("6. List overdue items");
        System.out.println("7. Show a member's loans");
        System.out.println("8. Move time forward (days)");
        System.out.println("9. List the members");
        System.out.println("0. Quit");
    }

    // ---- menu actions ----

    private void showCatalogue() {
        List<Item> items = library.getItems();
        if (items.isEmpty()) {
            System.out.println("The catalogue is empty.");
            return;
        }
        // One loop over the parent type: each item describes itself in its own way.
        for (Item item : items) {
            System.out.println(item.describe());
        }
    }

    private void addItem() {
        System.out.println("1. Book   2. Magazine   3. Board game");
        int type = readIntInRange("Type: ", 1, 3);
        String code = readLine("Code (for example BK10): ");
        String title = readLine("Title: ");
        Genre genre = readGenre();
        try {
            Item item;
            if (type == 1) {
                String author = readLine("Author: ");
                item = new Book(code, title, genre, author);
            } else if (type == 2) {
                int issue = readInt("Issue number: ");
                item = new Magazine(code, title, genre, issue);
            } else {
                int min = readInt("Minimum players: ");
                int max = readInt("Maximum players: ");
                item = new BoardGame(code, title, genre, min, max);
            }
            if (library.addItem(item)) {
                System.out.println("Added: " + item);
            } else {
                System.out.println("An item with that code already exists.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Could not add the item: " + e.getMessage());
        }
    }

    private void registerMember() {
        String id = readLine("Member ID (for example M004): ");
        String name = readLine("Name: ");
        try {
            Member member = new Member(id, name);
            if (library.addMember(member)) {
                System.out.println("Registered: " + member);
            } else {
                System.out.println("A member with that ID already exists.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Could not register the member: " + e.getMessage());
        }
    }

    private void lendItem() {
        String memberId = readLine("Member ID: ");
        String itemCode = readLine("Item code: ");
        LendResult result = library.lend(memberId, itemCode);
        System.out.println(result.getMessage());
    }

    private void takeBackItem() {
        String itemCode = readLine("Item code: ");
        Loan loan = library.takeBack(itemCode);
        if (loan == null) {
            System.out.println("That item is not on loan.");
            return;
        }
        int today = library.getToday();
        System.out.println(loan.getItem().getTitle() + " is back from " + loan.getMember().getName() + ".");
        if (loan.isOverdue(today)) {
            System.out.println("It was " + loan.getDaysLate(today) + " day(s) late. Late fee: "
                    + String.format("%.2f", loan.getLateFee(today)));
        } else {
            System.out.println("Returned on time. No fee.");
        }
    }

    private void listOverdue() {
        List<Loan> overdue = library.getOverdueLoans();
        if (overdue.isEmpty()) {
            System.out.println("Nothing is overdue.");
            return;
        }
        int today = library.getToday();
        for (Loan loan : overdue) {
            System.out.println(loan + " - " + loan.getDaysLate(today) + " day(s) late, fee "
                    + String.format("%.2f", loan.getLateFee(today)));
        }
    }

    private void showMemberLoans() {
        String id = readLine("Member ID: ");
        Member member = library.findMember(id);
        if (member == null) {
            System.out.println("There is no member with that ID.");
            return;
        }
        List<Loan> loans = member.getLoans();
        System.out.println(member);
        if (loans.isEmpty()) {
            System.out.println("No loans at the moment.");
            return;
        }
        for (Loan loan : loans) {
            String state = loan.isOverdue(library.getToday()) ? "OVERDUE" : "on time";
            System.out.println("  " + loan + " [" + state + "]");
        }
    }

    private void advanceDays() {
        int days = readInt("How many days? ");
        try {
            library.advanceDays(days);
            System.out.println("It is now day " + library.getToday() + ".");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void listMembers() {
        List<Member> members = library.getMembers();
        if (members.isEmpty()) {
            System.out.println("There are no members yet.");
            return;
        }
        for (Member member : members) {
            System.out.println(member);
        }
    }

    // ---- reading input safely ----

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int readInt(String prompt) {
        while (true) {
            String text = readLine(prompt).trim();
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("Please type a whole number.");
            }
        }
    }

    private int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Please choose a number from " + min + " to " + max + ".");
        }
    }

    private Genre readGenre() {
        Genre[] genres = Genre.values();
        for (int i = 0; i < genres.length; i++) {
            System.out.println((i + 1) + ". " + genres[i].getLabel());
        }
        int choice = readIntInRange("Genre: ", 1, genres.length);
        return genres[choice - 1];
    }
}