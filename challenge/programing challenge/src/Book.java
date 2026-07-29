
 class Book {
    static int totalNoOfBooks;
    String author;
    String title;
    String isbn;


    boolean isBorrowed;
    boolean isRetured;

    static{
        totalNoOfBooks=0;
    }
    Book(String isbn, String title,String author){
        this.isbn=isbn;
        this.title=title;
        this.author=author;

    }

    Book(String isbn){

        this(isbn, "Unknown", "Unknown" );
    }

    static int getTotalNoOfBooks(){
        return totalNoOfBooks;

    }

    void borrowBook() {
        if (isBorrowed) {
            System.out.println("Book is already borrowed");
        } else {
            this.isBorrowed = true;
            System.out.println("Enjoy the book");
        }
    }
        void returnBook() {
            if (isBorrowed) {
                this.isBorrowed = false;
                System.out.println("hope  you enjoyed");
            }else{
                System.out.println("This book is already in library");
            }

        }
    public static void main(String[] args){
        Book designthings=new Book("1","Design","Author");
        Book mybook=new Book("2");
        System.out.println(Book.getTotalNoOfBooks());
        designthings.borrowBook();
        mybook.borrowBook();
        designthings.borrowBook();
        designthings.returnBook();
        designthings.returnBook();



    }

}