package libraryManagement.library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        Admin admin = new Admin("admin1", "Library Admin");

        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book (Admin)");
            System.out.println("2. View All Books");
            System.out.println("3. Register Member");
            System.out.println("4. View All Members");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String bookId = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    Book book = new Book(bookId, title, author, true);
                    admin.addBook(library, book);
                    break;

                case 2:
                    library.viewAllBooks();
                    break;

                case 3:
                    System.out.print("Enter Member ID: ");
                    String memberId = sc.nextLine();
                    System.out.print("Enter Member Name: ");
                    String memberName = sc.nextLine();
                    Member member = new Member(memberId, memberName);
                    library.registerMember(member);
                    break;

                case 4:
                    library.viewAllMembers();
                    break;

                case 5:
                    System.out.print("Enter Member ID: ");
                    String memId = sc.nextLine();
                    System.out.print("Enter Book ID to borrow: ");
                    String borrowBookId = sc.nextLine();
                    library.borrowBook(memId, borrowBookId);
                    break;

                case 6:
                    System.out.print("Enter Member ID: ");
                    String returnMemId = sc.nextLine();
                    System.out.print("Enter Book ID to return: ");
                    String returnBookId = sc.nextLine();
                    library.returnBook(returnMemId, returnBookId);
                    break;

                case 7:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
