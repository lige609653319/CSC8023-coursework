import java.math.BigDecimal;
import java.util.List;

public class BookStoreWindow {
    private String name;

    private List<Book> bookList;

    //constructor
    public BookStoreWindow(String name, List<Book> bookList) {
        this.name = name;
        this.bookList = bookList;
    }

    //getName
    public String getName() {
        return name;
    }

    //setName
    public void setName(String name) {
        this.name = name;
    }

    //getBookList
    public List<Book> getBookList() {
        return bookList;
    }

    //setBookList
    public void setBookList(List<Book> bookList) {
        this.bookList = bookList;
    }
    /**
     * getHigestValueBook,find the highest value by loop and return the valuable book
     */
    public Book getHigestValueBook(){
        // take care of the empty list
        if(bookList.isEmpty()){
            return null;
        }
        Book valuableBook = this.bookList.get(0);
        Double maxPrice = this.bookList.get(0).getPrice();
        for (Book book : this.bookList){
            if(book.getPrice()> maxPrice){
                maxPrice = book.getPrice();
                valuableBook = book;
            }
        }
        return valuableBook;
    }
    /**
     * getOldestBook,find the minimum value by loop and return the book with oldest year
     */
    public Book getOldestBook(){
        // take care of the empty list
        if(this.bookList.isEmpty()){
            return null;
        }
        Book oldestBook = this.bookList.get(0);
        Integer minYear =this.bookList.get(0).getYearPublished();
        for (Book book : this.bookList){
            if(book.getYearPublished() < minYear){
               minYear = book.getYearPublished();
               oldestBook = book;
            }
        }
        return oldestBook;
    }
    /**
     * getAverageBookValue,add the value of books together and then divide by the book amount to get the average result
     */
    public Double getAverageBookValue(){
        // take care of the empty list
        if(this.bookList.isEmpty()){
            return 0.0;
        }
        Double sum = 0.0;
        for(Book book : this.bookList){
            sum = sum + book.getPrice();
        }
        sum = sum/this.bookList.size();
        return sum;
    }
}
