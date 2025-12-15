package libraryManagement.library;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

  

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully: " + book.getTitle());
    }

    public void removeBook(String bookId) {
        Book bookToRemove = findBookById(bookId);
        if (bookToRemove != null) {
            books.remove(bookToRemove);
            System.out.println("Book removed: " + bookToRemove.getTitle());
        } else {
            System.out.println("Book with ID " + bookId + " not found.");
        }
    }

    public Book findBookById(String id) {
        for (Book book : books) {
            if (book.getId().equalsIgnoreCase(id)) {
                return book;
            }
        }
        return null;
    }

    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }
        System.out.println("----- Book List -----");
        for (Book book : books) {
            book.displayInfo();
        }
    }


    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Member registered: " + member.getName());
    }

    public Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getId().equalsIgnoreCase(memberId)) {
                return member;
            }
        }
        return null;
    }

    public void viewAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        System.out.println("----- Member List -----");
        for (Member member : members) {
            member.displayInfo();
        }
    }


    public void borrowBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);

        if (member == null) {
            System.out.println(" Member not found.");
            return;
        }

        if (book == null) {
            System.out.println(" Book not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println(" Book is currently not available.");
            return;
        }

        member.borrowBook(book);
        System.out.println(" Book borrowed successfully by " + member.getName());
    }

    public void returnBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);

        if (member == null || book == null) {
            System.out.println(" Member or Book not found.");
            return;
        }

        if (!member.getBorrowedBooks().contains(book)) {
            System.out.println(" This member did not borrow this book.");
            return;
        }

        member.returnBook(book);
        System.out.println(" Book returned successfully by " + member.getName());
    }
}
