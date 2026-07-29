public class book {
    String bookname;
    double price;
    book(String bookname,double price){
        this.bookname=bookname;
        this.price=price;

    }
    public String toString() {
        return "name:"+bookname+",price:"+price;
    }
}
