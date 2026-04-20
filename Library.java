import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Library.java
 * Handles all business logic: adding, searching, borrowing, returning books.
 * Also manages file-based persistence using Java Serialization.
 */
public class Library {

    private static final String DATA_FILE = "library_data.dat";

    private ArrayList<Book> books; // master list of all books

    // --- Constructor ---
    public Library() {
        books = loadData(); // load saved data on startup
        if (books == null) {
            books = new ArrayList<>();
            addSampleBooks(); // first run: populate with sample data
        }
    }

    // =========================================================
    //  CRUD Operations
    // =========================================================

    /** Add a new book. Returns false if Book ID already exists. */
    public boolean addBook(Book book) {
        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(book.getBookId())) {
                return false; // duplicate ID
            }
        }
        books.add(book);
        saveData();
        return true;
    }

    /** Remove a book by ID. Returns false if not found or currently borrowed. */
    public boolean removeBook(String bookId) {
        Book book = findById(bookId);
        if (book == null || !book.isAvailable()) return false;
        books.remove(book);
        saveData();
        return true;
    }

    /** Find a book by its ID. */
    public Book findById(String bookId) {
        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(bookId)) return b;
        }
        return null;
    }

    // =========================================================
    //  Search & Filter
    // =========================================================

    /** Return all books. */
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    /** Search by title or author (case-insensitive, partial match). */
    public List<Book> search(String query) {
        String q = query.toLowerCase().trim();
        return books.stream()
            .filter(b -> b.getTitle().toLowerCase().contains(q)
                      || b.getAuthor().toLowerCase().contains(q))
            .collect(Collectors.toList());
    }

    /** Filter by category ("All" returns every book). */
    public List<Book> filterByCategory(String category) {
        if (category == null || category.equalsIgnoreCase("All")) {
            return getAllBooks();
        }
        return books.stream()
            .filter(b -> b.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }

    /** Return only borrowed books. */
    public List<Book> getBorrowedBooks() {
        return books.stream()
            .filter(b -> !b.isAvailable())
            .collect(Collectors.toList());
    }

    // =========================================================
    //  Borrow / Return
    // =========================================================

    /**
     * Borrow a book.
     * @return true on success, false if unavailable or not found.
     */
    public boolean borrowBook(String bookId, String borrowerName, int days) {
        Book book = findById(bookId);
        if (book == null || !book.isAvailable()) return false;
        book.borrow(borrowerName, days);
        saveData();
        return true;
    }

    /**
     * Return a borrowed book.
     * @return the fine amount (0 if returned on time).
     */
    public double returnBook(String bookId) {
        Book book = findById(bookId);
        if (book == null || book.isAvailable()) return -1; // already available
        double fine = book.calculateFine();
        book.returnBook();
        saveData();
        return fine;
    }

    // =========================================================
    //  Statistics
    // =========================================================

    public int getTotalBooks()    { return books.size(); }
    public int getBorrowedCount() { return (int) books.stream().filter(b -> !b.isAvailable()).count(); }
    public int getAvailableCount(){ return getTotalBooks() - getBorrowedCount(); }

    // =========================================================
    //  Persistence
    // =========================================================

    @SuppressWarnings("unchecked")
    private ArrayList<Book> loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<Book>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Could not load data: " + e.getMessage());
            return null;
        }
    }

    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(books);
        } catch (Exception e) {
            System.err.println("Could not save data: " + e.getMessage());
        }
    }

    // =========================================================
    //  Sample Data (first-run only)
    // =========================================================

    private void addSampleBooks() {
        books.add(new Book("B001", "Clean Code",           "Robert C. Martin",  "Technology",  "A handbook of agile software craftsmanship."));
        books.add(new Book("B002", "The Great Gatsby",     "F. Scott Fitzgerald","Fiction",     "A story of the fabulously wealthy Jay Gatsby."));
        books.add(new Book("B003", "Sapiens",              "Yuval Noah Harari", "Non-Fiction", "A brief history of humankind."));
        books.add(new Book("B004", "Introduction to Algorithms","T. Cormen",    "Academic",    "The bible of algorithms and data structures."));
        books.add(new Book("B005", "1984",                 "George Orwell",     "Fiction",     "A dystopian social science fiction novel."));
        books.add(new Book("B006", "Atomic Habits",        "James Clear",       "Self-Help",   "Tiny changes, remarkable results."));
        books.add(new Book("B007", "The Pragmatic Programmer","Andrew Hunt",    "Technology",  "Your journey to mastery."));
        books.add(new Book("B008", "To Kill a Mockingbird","Harper Lee",        "Fiction",     "A novel about racial injustice in the Deep South."));
        saveData();
    }
}
