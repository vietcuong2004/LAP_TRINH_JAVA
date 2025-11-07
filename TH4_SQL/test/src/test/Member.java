package test;

import java.util.ArrayList;

public class Member {
    private String name;
    private String id;
    private Book[] borrowedBooks; 
    private int bookCount; 
    private final int CAPACITY = 5; 

    // Constructor
    public Member(String name, String id) {
        this.name = name;
        this.id = id;
        this.borrowedBooks = new Book[CAPACITY];
        this.bookCount = 0;
    }

    // Phương thức mượn sách
    public void borrowBook(Book book) {
        if (bookCount < CAPACITY) {
            borrowedBooks[bookCount] = book;
            bookCount++;
            book.checkOut();
            System.out.println(name + " da muon sach: " + book.getName());
        } else {
            System.out.println(name + " Chi duoc muon toi da " + CAPACITY + " sach.");
        }
    }

    // Phương thức trả sách
    public void returnBook(Book book) {
        for (int i = 0; i < bookCount; i++) {
            if (borrowedBooks[i].equals(book)) {
                book.returnBook();
                System.out.println(name + " da tra sach: " + book.getName());
                // Xóa sách khỏi danh sách mượn
                for (int j = i; j < bookCount - 1; j++) {
                    borrowedBooks[j] = borrowedBooks[j + 1];
                }
                borrowedBooks[--bookCount] = null;
                return;
            }
        }
        System.out.println("Sach khong co trong sach da muon cua " + name);
    }

    // Getter
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public Book[] getBorrowedBooks() {
        return borrowedBooks;
    }

    public int getBookCount() {
        return bookCount;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Member{name='" + name + "', id='" + id + "', borrowedBooks=[");
        for (int i = 0; i < bookCount; i++) {
            sb.append(borrowedBooks[i].toString());
            if (i < bookCount - 1) sb.append(", ");
        }
        sb.append("]}");
        return sb.toString();
    }
}
