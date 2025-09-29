

public class Book {
    private String id;
    private String title;
    private Integer yearPublished;
    private Double price;

    //constructor
    public Book(String id, String title, Integer yearPublished, Double price) {
        this.id = id;
        this.title = title;
        this.yearPublished = yearPublished;
        this.price = price;
    }

    //getId
    public String getId() {
        return id;
    }
    //setId
    public void setId(String id) {
        this.id = id;
    }
    //getTitle
    public String getTitle() {
        return title;
    }
    //setTitle
    public void setTitle(String title) {
        this.title = title;
    }
    //getYearPublished
    public Integer getYearPublished() {
        return yearPublished;
    }
    //setYearPublished
    public void setYearPublished(Integer yearPublished) {
        this.yearPublished = yearPublished;
    }
    //getPrice
    public Double getPrice() {
        return price;
    }
    //setPrice
    public void setPrice(Double price) {
        this.price = price;
    }
}
