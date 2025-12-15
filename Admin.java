    package libraryManagement.library;

public class Admin extends User {

    public Admin(String id, String name) {
        super(id, name);
    }

    public void addBook(Library library, Book book) {
        library.addBook(book);
    }

    public void removeBook(Library library, String bookId) {
        library.removeBook(bookId);
    }

    @Override
    public void displayInfo() {
        displayBasicInfo();
        System.out.println("Role: Admin");
        System.out.println("----------------------------------------");
    }
}
