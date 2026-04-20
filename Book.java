import java.io.Serializable;
import java.time.LocalDate;

/**
 * Book.java
 * Represents a book in the library system.
 * Implements Serializable for file-based data persistence.
 */
public class Book implements Serializable {

    private static final long serialVersionUID = 1L;

    // --- Fields ---
    private String bookId;
    private String title;
    private String author;
    private String category;
    private String description;
    private boolean available;         // true = on shelf, false = borrowed

    // Borrow details (null when not borrowed)
    private String borrowerName;
    private LocalDate borrowDate;
    private LocalDate returnDate;

    // --- Constructor ---
    public Book(String bookId, String title, String author,
                String category, String description) {
        this.bookId      = bookId;
        this.title       = title;
        this.author      = author;
        this.category    = category;
        this.description = description;
        this.available   = true;       // new books start as available
    }

    // --- Getters ---
    public String    getBookId()      { return bookId; }
    public String    getTitle()       { return title; }
    public String    getAuthor()      { return author; }
    public String    getCategory()    { return category; }
    public String    getDescription() { return description; }
    public boolean   isAvailable()    { return available; }
    public String    getBorrowerName(){ return borrowerName; }
    public LocalDate getBorrowDate()  { return borrowDate; }
    public LocalDate getReturnDate()  { return returnDate; }

    // --- Setters ---
    public void setTitle(String title)             { this.title = title; }
    public void setAuthor(String author)           { this.author = author; }
    public void setCategory(String category)       { this.category = category; }
    public void setDescription(String description) { this.description = description; }

    /**
     * Mark the book as borrowed.
     */
    public void borrow(String borrowerName, int days) {
        this.available     = false;
        this.borrowerName  = borrowerName;
        this.borrowDate    = LocalDate.now();
        this.returnDate    = LocalDate.now().plusDays(days);
    }

    /**
     * Mark the book as returned (reset borrow info).
     */
    public void returnBook() {
        this.available    = true;
        this.borrowerName = null;
        this.borrowDate   = null;
        this.returnDate   = null;
    }

    /**
     * Calculate remaining days until the return date.
     * Negative value means overdue.
     */
    public long getRemainingDays() {
        if (returnDate == null) return 0;
        return LocalDate.now().until(returnDate).getDays();
    }

    /**
     * Calculate fine for overdue books (₹5 per day overdue).
     */
    public double calculateFine() {
        long remaining = getRemainingDays();
        if (remaining >= 0) return 0.0;
        return Math.abs(remaining) * 5.0;
    }

    @Override
    public String toString() {
        return title + " by " + author;
    }
}
