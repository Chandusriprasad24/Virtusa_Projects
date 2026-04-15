package model;

public class BookCopy {
    private final int copyId;
    private final int bookId;
    private boolean available;
    public BookCopy(int copyId, int bookId) {
        this.copyId = copyId;
        this.bookId = bookId;
        this.available = true;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    public int getCopyId() {
        return copyId;
    }
    public int getBookId() {
        return bookId;
    }
    public boolean isAvailable() {
        return available;
    }
    @Override
    public String toString() {
        return "Copy Id :" + copyId + " Book Id :" + bookId + " Available :" + available;
    }
}
