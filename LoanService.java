import java.util.ArrayList;
import java.util.Date;

public class LoanService implements services {

    private ArrayList<Book> books;
    private ArrayList<User> users;

    LoanService(ArrayList<Book> books, ArrayList<User> users){
        this.books = books;
        this.users = users;
    }

//=====================================================================
    @Override
    public int borrowBook(int bookId, int userId) {

        User user = userFinder(userId);
        if(user == null){
            System.out.println("\nuser not found.");
            return 0;
        }

        Book book = bookFinder(bookId);
        if(book == null){
            System.out.println("\nbook not found.");
            return 0;
        }

        if(book.isBorrowed()){
            System.out.println("\nthis book not available to borrow.");
            return 0;
        }

        book.isBorrowedSetter(true);
        book.borrowedBySetter(userId);
        book.borrowedDateSetter(new Date());
        System.out.println("\nborrowed.");
        return 1;
    }
//=====================================================================
    @Override
    public int returnBook(int bookId, int userId) {

        Book book = bookFinder(bookId);
        if(book == null){
            System.out.println("\nbook not found.");
            return 0;
        }

        if(!book.isBorrowed()){
            System.out.println("\nbook does not borrowed.");
            return 0;
        }

        if(book.borrowedByGetter() != userId){
            System.out.println("\nanother user borrowed.");
            return 0;
        }

        book.isBorrowedSetter(false);
        book.borrowedBySetter(0);
        System.out.println("\nreturned.");
        return 1;
    }
//=====================================================================
    public User userFinder(int userId){
        try {
            for (User user : users) {
                if (user.IdGetter() == userId)
                    return user;
            }
        }
        catch(Exception e){
            System.out.println("\nerror : " + e.getMessage());
        }
        return null;
    }
//=====================================================================
    public Book bookFinder(int bookId){
        try {
            for (Book book : books) {
                if (book.bookIdGetter() == bookId)
                    return book;
            }
        }
        catch(Exception e){
            System.out.println("\nerror : " + e.getMessage());
        }
        return null;
    }

}
