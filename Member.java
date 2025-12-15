package libraryManagement.library;

import java.util.ArrayList;
import java.util.List;

public class Member extends User {
    private List<Book> borrowedBooks;

    public Member(String id, String name) {
        super(id, name);
        this.borrowedBooks = new ArrayList<>();
    }

    public List<Book> getBorrowedBooks() {
        return this.borrowedBooks;
    }

    public void borrowBook(Book b) {
        borrowedBooks.add(b);
        b.markBorrowed();
    }

    public void returnBook(Book b) {
        borrowedBooks.remove(b);
        b.markReturned();
    }

    @Override
    public void displayInfo() {
        displayBasicInfo();
        System.out.println("Borrowed Books:");
        if (borrowedBooks.isEmpty()) {
            System.out.println("  None");
        } else {
            for (Book book : borrowedBooks) {
                System.out.println("  - " + book.getTitle());
            }
        }
        System.out.println("----------------------------------------");
    }
}
