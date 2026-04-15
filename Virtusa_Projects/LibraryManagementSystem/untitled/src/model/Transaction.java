package model;
import java.time.LocalDate;
public class Transaction {
    private final int transactionId;
    private final int userId;
    private final int copyId;
    private final int bookId;
    private final LocalDate issueDate;
    private LocalDate returnDate;


    public Transaction(int transactionId,int bookId,int copyId,int userId,LocalDate issueDate){
        this.transactionId = transactionId;
        this.bookId = bookId;
        this.copyId = copyId;
        this.userId = userId;
        this.issueDate=issueDate;
        this.returnDate=null;
    }
    public LocalDate getIssueDate() {
        return issueDate;
    }
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
    public int getTransactionId() {
        return transactionId;
    }
    public int getBookId(){
        return bookId;
    }
    public int getCopyId() {
        return copyId;
    }
    public int getUserId() {
        return userId;
    }
    public  LocalDate getReturnDate() {
        return returnDate;
    }
    @Override
    public String toString() {
        return "Transaction Id: " + transactionId + ", Copy Id: " + copyId + ", User Id: " + userId +" IssueDate: " + issueDate +" ReturnDate: " + returnDate ;
    }

}
