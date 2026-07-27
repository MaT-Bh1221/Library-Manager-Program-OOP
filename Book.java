import java.io.Serializable;
import java.util.Date;

public class Book implements Serializable {

    private int bookId;
    private String title;
    private String author;
    private String subject;
    private boolean isBorrowed;
    private int borrowedBy;
    private String publishedYear;
    private Date borrowedDate;


    public Book(int bookId, String title, String author, String subject, String publishedDate){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.subject = subject;
        this.publishedYear = publishedDate;
        this.isBorrowed = false;
        this.borrowedBy = 0;
        this.borrowedDate = null;
    }

// setters
    public void isBorrowedSetter(boolean isBorrowed){
        this.isBorrowed = isBorrowed;
    }
    public void borrowedBySetter(int borrowedBy){
        this.borrowedBy = borrowedBy;
    }
    public void publishedYearSetter(String publishedYear){this.publishedYear = publishedYear;}
    public void borrowedDateSetter(Date borrowedDate){this.borrowedDate = borrowedDate;}
// getters
    public int bookIdGetter(){
        return bookId;
    }
    public String titleGetter(){
        return title;
    }
    public String authorGetter(){
        return author;
    }
    public String subjectGetter(){
        return subject;
    }
    public boolean isBorrowed(){
        return isBorrowed;
    }
    public int borrowedByGetter(){
        return borrowedBy;
    }
    public String publishedYearGetter(){
        return publishedYear;
    }
    public Date borrowedDateGetter(){
        return borrowedDate;
    }

    public void bookInfo(){
        System.out.println("Book ID : " + bookId);
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Subject : " + subject);
        System.out.println("Published Date : " + publishedYear);
        if(borrowedDate == null)
            System.out.println("Borrowed Date : ---- ");
        else
            System.out.println("Borrowed Date : " + borrowedDate);
    }
}
