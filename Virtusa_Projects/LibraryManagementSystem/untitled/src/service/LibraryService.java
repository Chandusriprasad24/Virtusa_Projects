package service;

import model.Transaction;
import model.User;
import model.Book;
import model.BookCopy;
import java.time.LocalDate;
import java.util.ArrayList;

import static util.FineCalculator.calculateFine;

public class LibraryService {
     private final ArrayList<Book> books;
     private final ArrayList<User> users;
     private final ArrayList<BookCopy> bookCopies;
     private final ArrayList<Transaction> transactions;

    public LibraryService() {
        books = new ArrayList<>();
        users = new ArrayList<>();
        transactions = new ArrayList<>();
        bookCopies = new ArrayList<>();
    }
    public void registerUser(User user) {
        users.add(user);
    }
    public void addBook(Book book) {
        books.add(book);
    }
    public void addBookCopy(int bookId,int noOfCopies){
        for (int i = 0; i < noOfCopies; i++) {
            bookCopies.add(new BookCopy(bookCopies.size()+1,bookId));
        }
    }
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("There is no books in the library");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void searchBook(String keyword) {
        boolean found = false;
        for(Book book:books) {
            String key=keyword.toLowerCase();
            if (book.getAuthor().toLowerCase().contains(key)
            || book.getTitle().toLowerCase().contains(key)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found){
            System.out.println("No matching books found");
        }
    }
    public void issueBook(int userId,int bookId) {
        boolean userExists = false;
        for (User user : users) {
            if (user.getUserId() == userId) {
                userExists = true;
                break;
            }
        }
        if (!userExists) {
            System.out.println("User does not exist");
            return;
        }
        for (BookCopy bookCopy : bookCopies) {
            if(bookCopy.getBookId()==bookId && bookCopy.isAvailable()){
                bookCopy.setAvailable(false);
                Transaction t=new Transaction(transactions.size()+1,bookCopy.getBookId(),bookCopy.getCopyId(),userId,LocalDate.now());
                transactions.add(t);
                System.out.println("Book issued Successfully (CopyId: "+bookCopy.getCopyId()+")");
                return;

            }
        }
        System.out.println("No copies Available");
    }
    public void returnBook(int copyId){
        for (Transaction t:transactions) {
            if (t.getCopyId() == copyId && t.getReturnDate() == null) {
                t.setReturnDate(LocalDate.now());
                double res=calculateFine(t.getIssueDate(),t.getReturnDate());

                for (BookCopy bookCopy:bookCopies){
                    if (bookCopy.getCopyId()==copyId){
                        bookCopy.setAvailable(true);
                        break;
                    }
                }
                System.out.println("Book returned successfully");
                System.out.println("Fine: ₹"+res);

                return;
            }
        }
        System.out.println("Book was not issued");
    }
}
