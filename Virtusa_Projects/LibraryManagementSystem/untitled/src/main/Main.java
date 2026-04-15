package main;
import model.User;
import service.BookCopyDAO;
// import service.LibraryService;

import java.util.Scanner;
import model.Book;
import service.BookDAO;
import service.UserDAO;

import service.TransactionsDAO;

class Main{
        public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        // LibraryService libraryService=new LibraryService();
        BookDAO bookDAO=new BookDAO();
        UserDAO userDAO=new UserDAO();
        BookCopyDAO bookCopyDAO=new BookCopyDAO();
        TransactionsDAO transactionsDAO=new TransactionsDAO();
        while(true){

            System.out.println("1- Add book");
            System.out.println("2- View Books");
            System.out.println("3- Search Book");
            System.out.println("4- Register User");
            System.out.println("5- Issue Book");
            System.out.println("6- Return Book");
            System.out.println("7- Exit");

            System.out.print("Enter valid choice:");
            int choice=sc.nextInt();
            if(choice==1){
                System.out.println("Enter BookId:");
                int bookId=sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Title:");
                String title=sc.nextLine();

                System.out.println("Enter Author:");
                String author=sc.nextLine();

                Book book=new Book(bookId,title,author,true);
                bookDAO.addBook(book);

                System.out.println("Enter number of copies:");
                int copies=sc.nextInt();
                sc.nextLine();

                bookCopyDAO.addBookCopy(bookId,copies);
            }else if (choice==2){
                bookDAO.viewBooks();
            }else if (choice==3){
                System.out.println("Enter the keyword: ");
                String keyword=sc.next();
                bookDAO.searchBook(keyword);
            }else if (choice==4){
                System.out.println("Enter UserId:");
                int userId = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Name:");
                String name = sc.nextLine();

                User user = new User(userId, name);
                userDAO.registerUser(user);
            }
            else if (choice==5){
                System.out.println("Enter BookId:");
                int bookId=sc.nextInt();
                System.out.println("Enter UserId:");
                int userId=sc.nextInt();
                transactionsDAO.issueBook(userId,bookId);

            }else if (choice==6){
                System.out.println("Enter copyId:");
                int copyId=sc.nextInt();
                transactionsDAO.returnBook(copyId);
            }else if(choice == 7){
                System.out.println("Exiting...");
                break;
            }
            else{
                System.out.println("Invalid choice");
            }

        }
        sc.close();
    }
}
