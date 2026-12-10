import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class LibraryManagement {
    private final List<Book> books;

    public LibraryManagement() {
        books = new ArrayList<Book>();
    }

    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null.");
        }
        if (searchById(book.getId()) != null) {
            throw new IllegalArgumentException("A book with that ID already exists.");
        }
        books.add(book);
    }

    public List<Book> getAllBooks() {
        return Collections.unmodifiableList(new ArrayList<Book>(books));
    }

    public List<Book> getAvailableBooks() {
        List<Book> availableBooks = new ArrayList<Book>();
        for (Book book : books) {
            if (!book.isIssued()) {
                availableBooks.add(book);
            }
        }
        return Collections.unmodifiableList(availableBooks);
    }

    public Book searchById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public List<Book> searchByTitle(String title) {
        List<Book> matches = new ArrayList<Book>();
        if (title == null || title.trim().isEmpty()) {
            return matches;
        }

        String searchText = title.trim().toLowerCase(Locale.ROOT);
        for (Book book : books) {
            if (book.getTitle().toLowerCase(Locale.ROOT).contains(searchText)) {
                matches.add(book);
            }
        }
        return Collections.unmodifiableList(matches);
    }

    public boolean issueBook(int id) {
        Book book = searchById(id);
        return book != null && book.issue();
    }

    public boolean returnBook(int id) {
        Book book = searchById(id);
        return book != null && book.returnBook();
    }
}
