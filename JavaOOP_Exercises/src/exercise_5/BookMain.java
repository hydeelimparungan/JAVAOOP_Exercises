package exercise_5;
// Book.java
import java.util.ArrayList;

class Book {
    String title;
    String author;
    String ISBN;
    
    public Book(String title, String author, String ISBN) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }
}

// BookMain.java
public class BookMain {
    private ArrayList<Book> collection = new ArrayList<>();
    
    public void addBook(Book book) {
        collection.add(book);
        System.out.println("Added: " + book.title);
    }
    
    public void removeBook(String ISBN) {
        for (Book book : collection) {
            if (book.ISBN.equals(ISBN)) {
                collection.remove(book);
                System.out.println("Removed: " + book.title);
                return;
            }
        }
        System.out.println("Book not found!");
    }
    
    public static void main(String[] args) {
        BookMain library = new BookMain();
        Book book1 = new Book("Python Basics", "JOgo", "12345");
        Book book2 = new Book("OOP Deep LEarning", "virgo", "67890");
        
        library.addBook(book1);
        library.addBook(book2);
        library.removeBook("12345");
    }
}