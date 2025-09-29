import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class BookStoreWindowIO {

    private BookStoreWindow bookStore;

    public BookStoreWindowIO() {
        this.bookStore = new BookStoreWindow(null,new ArrayList<>());
    }

    /**
    * main method of the bookstore window,shows 4 options to user and they can choose what they want
    * after each choice, restart the loop again
    */
    public void windowsDisplayMenu() {
        while (true){
            System.out.println("Welcome to BookStore");
            System.out.println("Please choose your option:");
            System.out.println("1.Enter the name of the book store");
            System.out.println("2.Read in information on the books");
            System.out.println("3.Print a summary");
            System.out.println("4.Print statistics on books");
            String res = new Scanner(System.in).nextLine();
            // choices of the menu
            switch (res) {
                case "1":
                    changeNameOfStore();
                    break;
                case "2":
                    importCsvData("C:\\Users\\c5000593\\IdeaProjects\\BookStore\\src\\data.csv");
                    break;
                case "3":
                    showAllBooks();
                    break;
                case "4":
                    showStatistics();
                    break;
                default:
                    System.out.println("Invalid input");
                    break;
            }
        }
    }
    /**
     * set the name of bookstore
     */
    public void changeNameOfStore(){
        System.out.println("Pls Enter the name of the book store");
        String bookName = new Scanner(System.in).nextLine();
        bookStore.setName(bookName);
    }

    /**
     * import data from csv file,with a custom path
     */
    public void importCsvData(String path){
        String csvFile = path;
        String line;
        String csvSplitBy = ",";
        try {
            BufferedReader br = new BufferedReader(new FileReader(csvFile));
            // read each line of the file
            while ((line = br.readLine()) != null) {
                // split csv data by ","
                String[] fields = line.split(csvSplitBy);
                // fill each fields
                String id = fields[0];
                String title = fields[1];
                Integer yearPublished = Integer.parseInt(fields[2]);
                Double price = Double.parseDouble(fields[3]);
                // init new book entity
                Book book = new Book(id, title, yearPublished, price);
                // add them to the store
                bookStore.getBookList().add(book);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * use for loop to show each book's information
     */
    public void showAllBooks(){
        System.out.println("Book shop name: " + bookStore.getName());
        for(Book book : bookStore.getBookList()){
            System.out.println("Book Id: " +  book.getId() + ", Title:" +  book.getTitle() + ", Year published:" + book.getYearPublished() + ", Value: £" + book.getPrice());
        }
    }

    /**
     * finish the statistics of books
     */
    public void showStatistics(){
        System.out.println("The statistics on highest value, oldest book, and average value of the books:");
        // oldest book
        Book oldestBook = bookStore.getOldestBook();
        System.out.println("Oldest book:" + oldestBook.getTitle() + "(published " + oldestBook.getYearPublished() + "), £" + oldestBook.getPrice());
        // highest value book
        Book higestValueBook = bookStore.getHigestValueBook();
        System.out.println("Highest value book:" + higestValueBook.getTitle() + "(published " + higestValueBook.getYearPublished() + "), £" + higestValueBook.getPrice());;
        // average book value
        Double averageBookValue = bookStore.getAverageBookValue();
        //use printf to rounding the number to two decimal
        System.out.printf("Average value of books: £%.2f\n", averageBookValue);
    }

    /*
     * main method to start the whole programme
     */
    public static void main(String[] args) {
        BookStoreWindowIO bookStoreWindowIO = new BookStoreWindowIO();
        bookStoreWindowIO.windowsDisplayMenu();
    }

}
