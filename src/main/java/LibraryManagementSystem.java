/
*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.librarymanagement;

 *
 * @author Cindy PC
}
import java.util.Scanner;

// ------------------ Book Class ---------------------
class Book {
    private int id;
    private String title;
    private String author;
    private boolean isBorrowed;

    // Constructor
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    // Getters and Setters (Encapsulation)
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isBorrowed() { return isBorrowed; }

    public void borrowBook() { isBorrowed = true; }
    public void returnBook() { isBorrowed = false; }

    // Display book info
    public void displayInfo() {
        System.out.println(id + ". " + title + " by " + author + (isBorrowed ? " (Borrowed)" : " (Available)"));
    }
}

// ------------------ Library Class ---------------------
class Library {
    private Book[] books;
    private int bookCount;

    // Constructor
    public Library(int size) {
        books = new Book[size];
        bookCount = 0;
    }

    // Add a book
    public void addBook(Book book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full! Cannot add more books.");
        }
    }

    // Display all books
    public void displayBooks() {
        if (bookCount == 0) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("\n--- Library Books ---");
        for (int i = 0; i < bookCount; i++) {
            books[i].displayInfo();
        }
    }

    // Borrow a book by ID
    public void borrowBook(int id) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getId() == id) {
                if (!books[i].isBorrowed()) {
                    books[i].borrowBook();
                    System.out.println("You borrowed \"" + books[i].getTitle() + "\"");
                } else {
                    System.out.println("Sorry, this book is already borrowed.");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Return a book by ID
    public void returnBook(int id) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getId() == id) {
             if (books[i].isBorrowed()) {
                    books[i].returnBook();
                    System.out.println("You returned \"" + books[i].getTitle() + "\"");
                } else {
                    System.out.println("This book was not borrowed.");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }
}

// ------------------ Main Class ---------------------
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library(100); // Library can hold 100 books

        // Add some demo books
        library.addBook(new Book(1, "Java Programming", "James Gosling"));
        library.addBook(new Book(2, "Clean Code", "Robert C. Martin"));
        library.addBook(new Book(3, "Data Structures", "Mark Allen Weiss"));

        int choice;
        do {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Display all books");
            System.out.println("2. Add a new book");
            System.out.println("3. Borrow a book");
            System.out.println("4. Return a book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    library.displayBooks();
                    break;
                case 2:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;
                case 3:
                    System.out.print("Enter Book ID to borrow: ");
                    int borrowId = sc.nextInt();
                    library.borrowBook(borrowId);
                    break;
                case 4:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    library.returnBook(returnId);
                    break;
                case 5:
                    System.out.println("Thank you for using the Library System!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}