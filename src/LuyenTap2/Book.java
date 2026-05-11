package LuyenTap2;
//        +---------------------------------------------------+
//        |                       Book                        |
//        +---------------------------------------------------+
//        | - title: String                                   |
//        | - author: String                                  |
//        | - price: double                                   |
//        +---------------------------------------------------+
//        | + Book(title: String, author: String, price: double)|
//        | + printInfo(): void                               |
//        +---------------------------------------------------+
public class Book {
    private String title;
    private String author;
    private double price;

    public Book() {
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public void printInfo() {
        System.out.println("title: " + title);
        System.out.println("author: " + author);
        System.out.println("price: " + price);
        System.out.println();
    }
}
