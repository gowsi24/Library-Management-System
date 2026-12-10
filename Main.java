import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final LibraryManagement LIBRARY = new LibraryManagement();

    public static void main(String[] args) {
        System.out.println("Welcome to the Library Management System");

        boolean running = true;
        while (running) {
            showMenu();
            Integer choice = readInteger("Choose an option: ");
            if (choice == null) {
                break;
            }

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewAvailableBooks();
                    break;
                case 3:
                    searchBookById();
                    break;
                case 4:
                    searchBooksByTitle();
                    break;
                case 5:
                    issueBook();
                    break;
                case 6:
                    returnBook();
                    break;
                case 7:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Please choose a number from 1 to 7.");
            }
            System.out.println();
        }

        SCANNER.close();
    }

    private static void showMenu() {
        System.out.println("1. Add a book");
        System.out.println("2. View all available books");
        System.out.println("3. Search by book ID");
        System.out.println("4. Search by title");
        System.out.println("5. Issue a book");
        System.out.println("6. Return a book");
        System.out.println("7. Exit");
    }

    private static void addBook() {
        Integer id = readInteger("Enter book ID: ");
        if (id == null) {
            return;
        }

        String title = readText("Enter book title: ");
        if (title == null) {
            return;
        }
        String author = readText("Enter author name: ");
        if (author == null) {
            return;
        }

        try {
            LIBRARY.addBook(new Book(id, title, author));
            System.out.println("Book added successfully.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Could not add book: " + exception.getMessage());
        }
    }

    private static void viewAvailableBooks() {
        List<Book> books = LIBRARY.getAvailableBooks();
        if (books.isEmpty()) {
            System.out.println("There are no available books right now.");
            return;
        }

        System.out.println("Available books:");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private static void searchBookById() {
        Integer id = readInteger("Enter book ID to search: ");
        if (id == null) {
            return;
        }

        Book book = LIBRARY.searchById(id);
        if (book == null) {
            System.out.println("No book found with ID " + id + ".");
        } else {
            System.out.println(book);
        }
    }

    private static void searchBooksByTitle() {
        String title = readText("Enter all or part of the book title: ");
        if (title == null) {
            return;
        }

        List<Book> matches = LIBRARY.searchByTitle(title);
        if (matches.isEmpty()) {
            System.out.println("No matching books found.");
            return;
        }

        for (Book book : matches) {
            System.out.println(book);
        }
    }

    private static void issueBook() {
        Integer id = readInteger("Enter book ID to issue: ");
        if (id == null) {
            return;
        }

        Book book = LIBRARY.searchById(id);
        if (book == null) {
            System.out.println("No book found with ID " + id + ".");
        } else if (LIBRARY.issueBook(id)) {
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("That book is already issued.");
        }
    }

    private static void returnBook() {
        Integer id = readInteger("Enter book ID to return: ");
        if (id == null) {
            return;
        }

        Book book = LIBRARY.searchById(id);
        if (book == null) {
            System.out.println("No book found with ID " + id + ".");
        } else if (LIBRARY.returnBook(id)) {
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("That book was not issued.");
        }
    }

    private static Integer readInteger(String prompt) {
        while (true) {
            String input = readText(prompt);
            if (input == null) {
                return null;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()) {
            System.out.println();
            return null;
        }
        return SCANNER.nextLine().trim();
    }
}
