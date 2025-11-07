
package test;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static List<Book> getBorrowedBooks(ArrayList<Member> members) {
        List<Book> allBorrowedBooks = new ArrayList<>();

        for (Member member : members) {
            Book[] borrowedBooks = member.getBorrowedBooks();
            for (int i = 0; i < member.getBookCount(); i++) {
                allBorrowedBooks.add(borrowedBooks[i]);
            }
        }

        return allBorrowedBooks;
    }

    public static void main(String[] args) {
        // Tạo sách
        Book book1 = new Book("Book1", "Author1");
        Book book2 = new Book("Book2", "Author2");
        Book book3 = new Book("Book3", "Author3");
        Book book4 = new Book("Book4", "Author4");

        // Tạo thành viên
        Member member1 = new Member("Author1", "M001");
        Member member2 = new Member("Author2", "M002");

        // Thành viên mượn sách
        member1.borrowBook(book1);
        member1.borrowBook(book2);
        member2.borrowBook(book3);
        member2.borrowBook(book4);

        // Danh sách thành viên
        ArrayList<Member> members = new ArrayList<>();
        members.add(member1);
        members.add(member2);

 
        List<Book> borrowedBooks = getBorrowedBooks(members);

        // In danh sách sách đã mượn
        System.out.println("Danh sach da muon:");
        for (Book book : borrowedBooks) {
            System.out.println(book);
        }
    }
}
