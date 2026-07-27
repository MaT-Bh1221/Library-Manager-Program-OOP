import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    private LoanService loanService = new LoanService(books, users);

//=====================================================================
    public int userIdGenerator(){
        while(true) {
            boolean isDuplicate = false;
            int id = (int) (Math.random() * (9_000_000) + 1_000_000);

            for (User user : users) {
                if (user.IdGetter() == id) {
                    isDuplicate = true;
                }
            }

            if (!isDuplicate)
                return id;
        }
    }
//=====================================================================
    public int bookIdGenerator(){
        while(true) {
            boolean isDuplicate = false;
            int id = (int) (Math.random() * (9_000_000) + 1_000_000);

            for (Book book : books) {
                if (book.bookIdGetter() == id) {
                    isDuplicate = true;
                }
            }

            if (!isDuplicate)
                return id;
        }
    }
//=====================================================================
    public void addUser(){
        try {
            userType userRole;
            Scanner sc = new Scanner(System.in);

            System.out.println("enter first name : ");
            String fName = sc.nextLine().trim();
            System.out.println("enter last name : ");
            String lName = sc.nextLine().trim();
            System.out.println("enter membership Number of user : ");
            int studentNumber;
            while(true) {
                try {
                    studentNumber = Integer.parseInt(sc.nextLine().trim());
                    break;
                }
                catch (NumberFormatException e){
                    System.out.println("invalid input, enter a number : ");
                }
            }
            System.out.println("enter user role (1 for student, 2 for professor) : ");
            while(true){
                try {
                    int set = Integer.parseInt(sc.nextLine().trim());
                    if (set == 1) {
                        userRole = userType.STUDENT;
                        break;
                    }
                    else if (set == 2) {
                        userRole = userType.PROFESSOR;
                        break;
                    }
                    else
                        System.out.println("invalid, try again : ");
                }
                catch (NumberFormatException e){
                    System.out.println("invalid input. enter 1 or 2 : ");
                }
            }
            int id = userIdGenerator();
            users.add(new User(fName, lName, id, studentNumber, userRole));
            saveUsers();
            System.out.println("\nuser (ID : " + id + ") added.");
        }
        catch(Exception e){
            System.out.println("\nerror : invalid input.");
        }
    }
//=====================================================================
    public void addBook(){
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter title : ");
            String title = sc.nextLine().trim();
            System.out.println("enter author : ");
            String author = sc.nextLine().trim();
            System.out.println("enter subject : ");
            String subject = sc.nextLine().trim();
            System.out.println("enter Published Year : ");
            String publishedYear;
            while(true){
                publishedYear = sc.nextLine().trim();
                try {
                    if (!publishedYear.isEmpty()) {
                        Integer.parseInt(publishedYear);
                        break;
                    }
                }
                catch (NumberFormatException e){
                    System.out.println("invalid input. enter number only : ");
                }
            }
            int id = bookIdGenerator();
            books.add(new Book(id, title, author, subject, publishedYear));
            saveBooks();
            System.out.println("\nbook (ID : " + id + ") added.");
        }
        catch(Exception e){
            System.out.println("\nerror : invalid input.");
        }
    }
//=====================================================================
    public void removeUser(){
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter user id : ");
            int userId = sc.nextInt();
            User user = loanService.userFinder(userId);
            if (user == null) {
                System.out.println("\nuser not found.");
                return;
            }

            boolean isBorrowed = false;
            for (Book book : books) {
                if (book.borrowedByGetter() == userId) {
                    isBorrowed = true;
                    break;
                }
            }

            if (isBorrowed) {
                System.out.println("\ncannot remove because this user has borrowed some books.\n");
                return;
            }


            users.remove(user);
            saveUsers();
            System.out.println("\nuser removed.");
        }
        catch(Exception e){
            System.out.println("\nerror : " + e.getMessage());
        }
    }
//=====================================================================
    public void removeBook(){
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter book id : ");
            int bookId = sc.nextInt();
            Book book = loanService.bookFinder(bookId);
            if (book == null) {
                System.out.println("\nbook not found.");
                return;
            }

            if (book.borrowedByGetter() != 0) {
                throw new BookBorrowedException("Book is borrowed.");
            }

            books.remove(book);
            System.out.println("\nbook removed.");
            saveBooks();
        }
        catch (BookBorrowedException e){
        System.out.println(e.getMessage());
        }
        catch(Exception e){
            System.out.println("\nerror : " + e.getMessage());
        }
    }
//=====================================================================
    public void searchUser(){
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter user id : ");
            int userId = sc.nextInt();
            User user = loanService.userFinder(userId);
            if (user == null){
                throw new UserNotFoundException("\nUser Not Found!");
            }
            user.userInfo();
        }
        catch (UserNotFoundException e){
            System.out.println(e.getMessage());
        }
        catch(Exception e){
            System.out.println("\nerror : " + e.getMessage());
        }
    }
//=====================================================================
    public void searchBook(){
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter book id : ");
            int bookId = sc.nextInt();
            Book book = loanService.bookFinder(bookId);
            if (book == null){
                throw new BookNotFoundException("\nBook Not Found!");
            }
            book.bookInfo();
        }
        catch (BookNotFoundException e){
            System.out.println(e.getMessage());
        }
        catch(Exception e){
            System.out.println("\nerror : " + e.getMessage());
        }
    }
//=====================================================================
    public void usersList(){
        if(users.isEmpty()) {
            System.out.println("\nusers list is empty.");
            return;
        }
        for(User user : users){
            System.out.println("======================================");
            user.userInfo();
        }
        System.out.println("======================================");
    }
//=====================================================================
    public void booksList(){
        if(books.isEmpty()) {
            System.out.println("\nbooks list is empty.");
            return;
        }
        for(Book book : books){
            System.out.println("======================================");
            book.bookInfo();
        }
        System.out.println("======================================");
    }
//=====================================================================
    public void saveUsers(){
        try(ObjectOutputStream users_file = new ObjectOutputStream(new FileOutputStream("users.data"))){
            users_file.writeObject(users);
            loanService = new LoanService(books, users);
            System.out.println("\nsaved.");
        }
        catch (IOException e){
            System.out.println("\nusers list save error : " + e.getMessage());
        }
    }
//=====================================================================
    public void saveBooks(){
        try(ObjectOutputStream books_file = new ObjectOutputStream(new FileOutputStream("books.data"))){
            books_file.writeObject(books);
            loanService = new LoanService(books, users);
            System.out.println("\nsaved.");
        }
        catch (IOException e){
            System.out.println("\nbooks list save error : " + e.getMessage());
        }
    }
//=====================================================================
    public void loadData(){
        try(ObjectInputStream users_file = new ObjectInputStream(new FileInputStream("users.data"))){
            users = (ArrayList<User>)users_file.readObject();
            System.out.println("\nloaded.");
        }
        catch (FileNotFoundException e){
            System.out.println("\nusers list file not found.");
        }
        catch (IOException | ClassNotFoundException e){
            System.out.println("\nusers list load error : " + e.getMessage());
        }

        try(ObjectInputStream books_file = new ObjectInputStream(new FileInputStream("books.data"))){
            books = (ArrayList<Book>)books_file.readObject();
            System.out.println("\nloaded.");
        }
        catch (FileNotFoundException e){
            System.out.println("\nBooks list file not found.");
        }
        catch (IOException | ClassNotFoundException e){
            System.out.println("\nBooks list load error : " + e.getMessage());
        }

        loanService = new LoanService(books, users);
    }

//=====================================================================
    public void borrowBook(){
        if(books.isEmpty()){
            System.out.println("\nno book to borrow.");
            return;
        }
        if(users.isEmpty()){
            System.out.println("\nno user to borrow.");
            return;
        }
        try{
            Scanner sc = new Scanner(System.in);
            System.out.println("enter book id : ");
            int bookId = sc.nextInt();
            System.out.println("enter user id : ");
            int userId = sc.nextInt();
            int result = loanService.borrowBook(bookId, userId);

            if(result == 1)
                saveBooks();
        }
        catch (Exception e){
            System.out.println("\nerror : " + e.getMessage());
        }

    }
//=====================================================================
    public void returnBook(){
        if(books.isEmpty()){
            System.out.println("\nno book to return.");
            return;
        }

        if(users.isEmpty()){
            System.out.println("\nno user to return.");
            return;
        }
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter book id : ");
            int bookId = sc.nextInt();
            System.out.println("enter user id : ");
            int userId = sc.nextInt();
            int result = loanService.returnBook(bookId, userId);

            if(result == 1)
                saveBooks();
        }
        catch (Exception e){
            System.out.println("\nerror : " + e.getMessage());
        }
    }
//=====================================================================
    public void loanState(){
        try {
            if(books.isEmpty()){
                System.out.println("\nno book to check.");
                return;
            }

            Scanner sc = new Scanner(System.in);
            System.out.println("enter book id : ");
            int bookId = sc.nextInt();
            Book book = loanService.bookFinder(bookId);

            if(book == null) {
                System.out.println("\nbook not found.");
                return;
            }

            if(book.isBorrowed()) {
                User user = loanService.userFinder(book.borrowedByGetter());
                System.out.println("\nthis book borrowed by (" + user.fNameGetter() + " " + user.lNameGetter() + " - user ID : " + user.IdGetter() + ") and not available to borrow.");
            }
            else
                System.out.println("\nthis book is available to borrow.");
        }
        catch (Exception e){
            System.out.println("\nerror : " + e.getMessage());
        }
    }
//=====================================================================
    public void report(){
        int available = 0, borrowed = 0;

        for (Book book : books) {
            if(book.isBorrowed())
                borrowed++;
            else
                available++;
        }

        System.out.println("\n===================");
        System.out.println("Report Of Library");
        System.out.println("Total books : " + books.size());
        System.out.println("Total users : " + users.size());
        System.out.println("Available books : " + available);
        System.out.println("Borrowed books : " + borrowed);
        System.out.println("===================\n");

    }
//=====================================================================
    public void sortBooks() {
        if (books.isEmpty()) {
            System.out.println("\nno books to sort.");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("\n<Sort Books menu\n" +
                "|1. Sort by Title (A-Z)      |\n" +
                "|2. Sort by Year (New to Old)|\n" +
                "|3. Sort by Author (A-Z)     |\n" +
                "|0. back                     |"
        );

        try {
            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1:
                    books.sort(new Comparator<Book>() {
                        @Override
                        public int compare(Book book1, Book book2) {
                            String title1 = book1.titleGetter().toLowerCase();
                            String title2 = book2.titleGetter().toLowerCase();

                            if (title1.compareTo(title2) < 0) {
                                return -1;
                            }
                            else if (title1.compareTo(title2) > 0) {
                                return 1;
                            }
                            else {
                                return 0;
                            }
                        }
                    });
                    System.out.println("\nSorted by Title.");
                    break;

                case 2:
                    books.sort(new Comparator<Book>() {
                        @Override
                        public int compare(Book book1, Book book2) {
                            try {
                                String yearString1 = book1.publishedYearGetter().trim();
                                int year1 = Integer.parseInt(yearString1);

                                String yearString2 = book2.publishedYearGetter().trim();
                                int year2 = Integer.parseInt(yearString2);

                                if (year1 < year2) {
                                    return 1;
                                }
                                else if (year1 > year2) {
                                    return -1;
                                }
                                else {
                                    return 0;
                                }

                            }
                            catch (NumberFormatException e) {
                                return 0;
                            }
                        }
                    });
                    System.out.println("\nSorted by Year (New to Old).");
                    break;

                case 3:
                    books.sort(new Comparator<Book>() {
                        @Override
                        public int compare(Book book1, Book book2) {
                            String author1 = book1.authorGetter().toLowerCase();
                            String author2 = book2.authorGetter().toLowerCase();

                            if (author1.compareTo(author2) < 0) {
                                return -1;
                            }
                            else if (author1.compareTo(author2) > 0) {
                                return 1;
                            }
                            else {
                                return 0;
                            }
                        }
                    });
                    System.out.println("\nSorted by Author.");
                    break;

                default:
                    System.out.println("\ninvalid choice.");
            }

        }
        catch (NumberFormatException e) {
            System.out.println("\ninvalid input.");
        }
    }

//=====================================================================
    public void advancedBookSearch() {
        if (books.isEmpty()) {
            System.out.println("\nno books to search.");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("\n<Advanced Search menu\n" +
                "|1. Search by Author        |\n" +
                "|2. Search by Subject       |\n" +
                "|3. search by Title         |\n" +
                "|4. Search by published Year|\n" +
                "|0. back                    |\n"
        );

        try {
            int choice = Integer.parseInt(sc.nextLine().trim());
            boolean found = false;

            switch (choice) {
                case 1:
                    System.out.print("Enter author name : ");
                    String author = sc.nextLine().trim();
                    for (Book book : books) {
                        if (book.authorGetter().toLowerCase().contains(author.toLowerCase())) {
                            System.out.println("===================");
                            book.bookInfo();
                            System.out.println("===================");
                            found = true;
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter subject : ");
                    String subject = sc.nextLine().trim();
                    for (Book book : books) {
                        if (book.subjectGetter().toLowerCase().contains(subject.toLowerCase())) {
                            System.out.println("===================");
                            book.bookInfo();
                            System.out.println("===================");
                            found = true;
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter title : ");
                    String title = sc.nextLine().trim();
                    for (Book book : books) {
                        if (book.subjectGetter().toLowerCase().contains(title.toLowerCase())) {
                            System.out.println("===================");
                            book.bookInfo();
                            System.out.println("===================");
                            found = true;
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter published year : ");
                    String year = sc.nextLine().trim();
                    for (Book book : books) {
                        if (book.publishedYearGetter().equals(year)) {
                            System.out.println("===================");
                            book.bookInfo();
                            System.out.println("===================");
                            found = true;
                        }
                    }
                    break;

                case 0:
                    return;

                default:
                    System.out.println("\ninvalid choice.");
                    return;
            }

            if (!found)
                System.out.println("\nNo books found.");

        }
        catch (NumberFormatException e) {
            System.out.println("\ninvalid input.");
        }
    }

//=====================================================================
    public void menu(){

        while(true) {
            try {

                System.out.println("\n<welcome to main menu\n" +
                        "|1. users management|\n" +
                        "|2. book management |\n" +
                        "|3. loan service    |\n" +
                        "|4. report          |\n" +
                        "|0. exit program    |"
                );
                Scanner scm = new Scanner(System.in);
                char func = scm.nextLine().charAt(0);

                if (func == '1')
                    subMenu1(scm);
                else if (func == '2')
                    subMenu2(scm);
                else if (func == '3')
                    subMenu3(scm);
                else if (func == '4')
                    report();
                else if (func == '0') {
                    System.out.println("Closing Program...");
                    return;
                } else
                    System.out.println("\ninvalid command.");
            }
            catch (Exception e){
                System.out.println("unknown error, \nbacked to main menu.");
            }
        }
    }
//=====================================================================
    public void subMenu1(Scanner scm){
        while(true){

            System.out.println(
                    "\n<user management menu :\n" +
                    "|1. add user   |\n" +
                    "|2. remove user|\n" +
                    "|3. users list |\n" +
                    "|4. search user|\n" +
                    "|0. back       |"
            );
            char func = scm.nextLine().charAt(0);

            if(func == '1')
                addUser();
            else if(func == '2')
                removeUser();
            else if(func == '3')
                usersList();
            else if(func == '4')
                searchUser();
            else if(func == '0')
                break;
            else
                System.out.println("\ninvalid command.");
        }
    }

    public void subMenu2(Scanner scm){
        while(true){

            System.out.println(
                    "\n<book management menu :\n" +
                    "|1. add book       |\n" +
                    "|2. remove book    |\n" +
                    "|3. books list     |\n" +
                    "|4. search book    |\n" +
                    "|5. Advanced search|\n" +
                    "|6. Sort books list|\n" +
                    "|0. back           |"
            );
            char func = scm.nextLine().charAt(0);

            if(func == '1')
                addBook();
            else if(func == '2')
                removeBook();
            else if(func == '3')
                booksList();
            else if(func == '4')
                searchBook();
            else if(func == '5')
                advancedBookSearch();
            else if(func == '6')
                sortBooks();
            else if(func == '0')
                break;
            else
                System.out.println("\ninvalid command.");
        }
    }

    public void subMenu3(Scanner scm){
        while(true){

            System.out.println(
                    "\n<loan service menu :\n" +
                    "|1. borrow a book     |\n" +
                    "|2. return a book     |\n" +
                    "|3. loan state checker|\n" +
                    "|0. back              |"
            );
            char func = scm.nextLine().charAt(0);

            if(func == '1')
                borrowBook();
            else if(func == '2')
                returnBook();
            else if(func == '3')
                loanState();
            else if(func == '0')
                break;
            else
                System.out.println("\ninvalid command.");
        }
    }

}
