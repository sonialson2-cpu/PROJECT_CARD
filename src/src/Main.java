package src;

/** Starts the program with some sample data already in the library. */
public class Main {

    public static void main(String[] args) {
        Library library = createSampleLibrary();
        new LibraryConsole(library).run();
    }

    private static Library createSampleLibrary() {
        Library library = new Library("Neighbourhood Library");

        library.addItem(new Book("BK01", "The Hobbit", Genre.FICTION, "J.R.R. Tolkien"));
        library.addItem(new Book("BK02", "A Brief History of Time", Genre.SCIENCE, "Stephen Hawking"));
        library.addItem(new Book("BK03", "Sapiens", Genre.HISTORY, "Yuval Noah Harari"));
        library.addItem(new Book("BK04", "Matilda", Genre.CHILDREN, "Roald Dahl"));
        library.addItem(new Magazine("MG01", "National Geographic", Genre.SCIENCE, 245));
        library.addItem(new Magazine("MG02", "Time", Genre.HISTORY, 12));
        library.addItem(new BoardGame("BG01", "Catan", Genre.GAMES, 3, 4));
        library.addItem(new BoardGame("BG02", "Ticket to Ride", Genre.GAMES, 2, 5));

        library.addMember(new Member("M001", "Ada Lovelace"));
        library.addMember(new Member("M002", "Alan Turing"));
        library.addMember(new Member("M003", "Grace Hopper"));

        // A few loans, and then time moves on, so there is already something overdue to show.
        library.lend("M001", "BK01");
        library.lend("M001", "MG01");
        library.lend("M002", "BG01");
        library.advanceDays(9);
        library.lend("M003", "BK02");

        return library;
    }
}