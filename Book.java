public class Book {
    private final int id;
    private final String title;
    private final String author;
    private boolean issued;

    public Book(int id, String title, String author) {
        if (id <= 0) {
            throw new IllegalArgumentException("Book ID must be a positive number.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be empty.");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author name cannot be empty.");
        }

        this.id = id;
        this.title = title.trim();
        this.author = author.trim();
        this.issued = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public boolean issue() {
        if (issued) {
            return false;
        }
        issued = true;
        return true;
    }

    public boolean returnBook() {
        if (!issued) {
            return false;
        }
        issued = false;
        return true;
    }

    @Override
    public String toString() {
        String status = issued ? "Issued" : "Available";
        return "ID: " + id + " | Title: " + title + " | Author: " + author
                + " | Status: " + status;
    }
}
