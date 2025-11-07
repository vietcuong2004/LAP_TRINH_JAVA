package GBook;

public class Book {
    private String BookID;
    private String Title;
    private String Author;
    private String Genre;
    private double Price;
    
    //setter and getter:

    public String getBookID() {
        return BookID;
    }

    public void setBookID(String BookID) {
        this.BookID = BookID;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String Title) {
        this.Title = Title;
    }

    public String getAuthor() {
        return Author;
    }

    public void setAuthor(String Author) {
        this.Author = Author;
    }

    public String getGenre() {
        return Genre;
    }

    public void setGenre(String Genre) {
        this.Genre = Genre;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double Price) {
        this.Price = Price;
    }
    
    //Constructor:
    public Book() {
    }

    public Book(String BookID, String Title, String Author, String Genre, double Price) {
        this.BookID = BookID;
        this.Title = Title;
        this.Author = Author;
        this.Genre = Genre;
        this.Price = Price;
    }
    
    
}
