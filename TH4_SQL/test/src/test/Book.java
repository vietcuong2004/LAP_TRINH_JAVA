package test;

public class Book {
    private String name;
    private String author;
    private boolean isCheckedOut;

    // Constructor
    public Book(String name, String author) {
        this.name = name;
        this.author = author;
        this.isCheckedOut = false; // Default trạng thái là chưa mượn
    }

    // Phương thức đánh dấu sách đã được trả
    public void returnBook() {
        isCheckedOut = false;
    }

    // Phương thức mượn sách
    public void checkOut() {
        isCheckedOut = true;
    }

    // Getter và Setter
    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isCheckedOut() {
        return isCheckedOut;
    }

    @Override
    public String toString() {
        return "Book{name='" + name + "', author='" + author + "', isCheckedOut=" + isCheckedOut + "}";
    }
}
