class BookNotFoundException extends Exception {
    public BookNotFoundException(String msg){
        super(msg);
    }
}

class UserNotFoundException extends Exception {
    public UserNotFoundException(String msg){
        super(msg);
    }
}

class BookBorrowedException extends Exception {
    public BookBorrowedException(String msg){
        super(msg);
    }
}