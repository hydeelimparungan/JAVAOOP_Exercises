package exercise_11;

import java.util.ArrayList;
// Book.java
class Book {
    String title;
    String author;
    
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();
    
    public void addBook(Book book) {
        books.add(book);
    }
    
    public void removeBook(String title) {
        books.removeIf(book -> book.title.equals(title));
    }
}

// LibraryMain.java
public class LibraryMain {
    public static void main(String[] args) {
        Library library = new Library();
        Book book1 = new Book("Java", "Author1");
        Book book2 = new Book("Python", "Author2");
        
        library.addBook(book1);
        library.addBook(book2);
        library.removeBook("Java");
        
        System.out.println("Books in library: " + library.books.size());
    }
}