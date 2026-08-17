import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.Year;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        printBanner();

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addBook(scanner, library);
                    break;
                case "2":
                    library.displayBooks();
                    break;
                case "3":
                    searchBook(scanner, library);
                    break;
                case "4":
                    running = false;
                    System.out.println("\nThank you for using the Library Management System. Goodbye!\n");
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number between 1 and 4.");
            }
        }

        scanner.close();
    }

    private static void printBanner() {
        System.out.println("==================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println("==================================");
    }

    private static void printMenu() {
        System.out.println("\n--------- Menu ---------");
        System.out.println(" 1 - Add Book");
        System.out.println(" 2 - Display Books");
        System.out.println(" 3 - Search Book");
        System.out.println(" 4 - Exit");
        System.out.println("-------------------------");
        System.out.print("Choose an option: ");
    }

    /**
     * Handles the "Add Book" flow with full input validation.
     */
    private static void addBook(Scanner scanner, Library library) {
        System.out.println("\n--- Add a New Book ---");
        String title = readNonEmptyString(scanner, "Enter title: ");

        if (library.hasBookWithTitle(title)) {
            System.out.println("A book with this title already exists. Book not added.");
            return;
        }

        String author = readValidAuthorName(scanner, "Enter author: ");
        int year = readValidYear(scanner, "Enter year: ");

        library.addBook(new Book(title, author, year));
        System.out.println("Book added successfully!");
    }

    /**
     * Handles the "Search Book" flow with input validation.
     */
    private static void searchBook(Scanner scanner, Library library) {
        System.out.println("\n--- Search for a Book ---");
        String title = readNonEmptyString(scanner, "Enter a book to search: ");
        library.searchBook(title);
    }

    private static String readNonEmptyString(Scanner scanner, String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
                continue;
            }
            return input;
        }
    }

    private static String readValidAuthorName(Scanner scanner, String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Author cannot be empty. Please try again.");
                continue;
            }

            if (!input.matches("[a-zA-Z .'-]+")) {
                System.out.println("Author name cannot contain numbers or special characters. Please try again.");
                continue;
            }

            return input;
        }
    }

    private static int readValidYear(Scanner scanner, String prompt) {
        int currentYear = Year.now().getValue();
        int year;

        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Year cannot be empty. Please try again.");
                continue;
            }

            try {
                year = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number (e.g., 2022).");
                continue;
            }

            if (year < 1000 || year > currentYear) {
                System.out.println("Please enter a realistic year between 1000 and " + currentYear + ".");
                continue;
            }

            return year;
        }
    }
}

/**
 * Manages a collection of Book objects: adding, displaying, and searching.
 */
class Library {
    private List<Book> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public boolean hasBookWithTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Displays all books in a neatly bordered table, with column widths
     * that adjust to fit the longest title/author in the list.
     */
    public void displayBooks() {
        System.out.println("\n--- Book List ---");

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        int titleWidth = "Title".length();
        int authorWidth = "Author".length();
        int yearWidth = "Year".length();

        for (Book book : books) {
            titleWidth = Math.max(titleWidth, book.getTitle().length());
            authorWidth = Math.max(authorWidth, book.getAuthor().length());
            yearWidth = Math.max(yearWidth, String.valueOf(book.getYear()).length());
        }

        // Add a little padding for readability
        titleWidth += 2;
        authorWidth += 2;
        yearWidth += 2;

        String border = "+" + "-".repeat(titleWidth) + "+" + "-".repeat(authorWidth) + "+" + "-".repeat(yearWidth) + "+";
        String rowFormat = "| %-" + (titleWidth - 1) + "s| %-" + (authorWidth - 1) + "s| %-" + (yearWidth - 1) + "s|%n";

        System.out.println(border);
        System.out.printf(rowFormat, "Title", "Author", "Year");
        System.out.println(border);

        for (Book book : books) {
            System.out.printf(rowFormat, book.getTitle(), book.getAuthor(), String.valueOf(book.getYear()));
        }

        System.out.println(border);
        System.out.println("Total books: " + books.size());
    }

    /**
     * Searches for a book by title (case-insensitive).
     */
    public void searchBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println("\nBook found!");
                System.out.println("------------------------");
                System.out.println(book.toDetailString());
                System.out.println("------------------------");
                return;
            }
        }
        System.out.println("Book not found!");
    }
}

/**
 * Represents a single book in the library.
 */
class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public String toDetailString() {
        return "Title:  " + title + "\n" +
               "Author: " + author + "\n" +
               "Year:   " + year;
    }
}