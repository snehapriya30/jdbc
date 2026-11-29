package LSM;
public class Book {
    private int bookId, availableCopies;
    private String bookName, author;

    public Book(int id, String name, String author, int copies) {
        bookId = id;
        bookName = name;
        this.author = author;
        availableCopies = copies;
    }

    public int getBookId() { return bookId; }
    public String getBookName() { return bookName; }
    public String getAuthor() { return author; }
    public int getAvailableCopies() { return availableCopies; }

    public String toString() {
        return bookId + " " + bookName + " " + author + " " + availableCopies;
    }
}
