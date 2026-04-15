package model;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean available;
    public Book(int bookId, String title, String author, boolean available) {
        this.bookId = bookId;
        this.title=title;
        this.author=author;
        this.available=available;
    }
    // Getters
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public int getBookId() {
        return bookId;
    }
    public boolean isAvailable() {
        return available;
    }
    @Override
    public String toString() {
        return "BookId:" + bookId + ", Title:" + title + ", Author:" + author + ", Available:" + available;
    }

}

