import java.util.*;

class Book {
    private String title;
    private List<String> authors;
    private int numberOfPages;
    private double price;
    private String publisher;
    private String isbn;


    public Book(String title, List<String> authors, int numberOfPages, double price, String publisher, String isbn) {
        this.title = title;
        this.authors = authors;
        this.numberOfPages = numberOfPages;
        this.price = price;
        this.publisher = publisher;
        this.isbn = isbn;
    }


    public String getTitle() { return title; }
    public List<String> getAuthors() { return authors; }
    public int getNumberOfPages() { return numberOfPages; }
    public double getPrice() { return price; }
    public String getPublisher() { return publisher; }
    public String getIsbn() { return isbn; }


    public void setTitle(String title) { this.title = title; }
    public void setAuthors(List<String> authors) { this.authors = authors; }
    public void setNumberOfPages(int numberOfPages) { this.numberOfPages = numberOfPages; }
    public void setPrice(double price) { this.price = price; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    
    public String toString() {
        return title + " (ISBN: " + isbn + ")";
    }
}



class Library {
    
    private List<Book> collection;

   
    public Library() {
        this.collection = new ArrayList<>();
    }

  
    public void addBook(Book book) {
        if (book != null) {
            collection.add(book);
            System.out.println("Added: " + book.getTitle());
        }
    }

        
    public boolean removeBook(String isbn) {
        for (int i = 0; i < collection.size(); i++) {
            if (collection.get(i).getIsbn().equals(isbn)) {
                System.out.println("Removed: " + collection.get(i).getTitle());
                collection.remove(i);
                return true;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found.");
        return false;
    }

   
    public double getTotalPrice() {
        double total = 0.0;
        for (Book book : collection) {
            total += book.getPrice();
        }
        return total;
    }

    // Method to print the number of copies available for each book
    // We use a HashMap to count occurrences of each title


    public void printCopyCounts() {
        Map<String, Integer> copyCounts = new HashMap<>();

        for (Book book : collection) {
            String title = book.getTitle();
           
            copyCounts.put(title, copyCounts.getOrDefault(title, 0) + 1);
        }

        System.out.println("\n--- Book Inventory ---");
        for (Map.Entry<String, Integer> entry : copyCounts.entrySet()) {
            System.out.println("Title: '" + entry.getKey() + "' | Copies available: " + entry.getValue());
        }
    }
    
}


public class Ass16 {
    public static void main(String[] args) {
       
        Library myLibrary = new Library();

        
        Book book1 = new Book("Effective Java", Arrays.asList("Joshua Bloch"), 412, 45.50, "Addison-Wesley", "978-0134685991");
        Book book2 = new Book("Clean Code", Arrays.asList("Robert C. Martin"), 464, 38.99, "Prentice Hall", "978-0132350884");
        Book book3 = new Book("Java Concurrency in Practice", Arrays.asList("Brian Goetz", "Tim Peierls"), 432, 50.00, "Addison-Wesley", "978-0321349606");
        
       
        Book book4 = new Book("Effective Java", Arrays.asList("Joshua Bloch"), 412, 45.50, "Addison-Wesley", "978-0134685991");

       
        System.out.println("--- Adding Books ---");
        myLibrary.addBook(book1);
        myLibrary.addBook(book2);
        myLibrary.addBook(book3);
        myLibrary.addBook(book4);

       
        double totalPrice = myLibrary.getTotalPrice();
        System.out.println("the total price of all books in library: " + totalPrice);

     
        myLibrary.printCopyCounts();
        
    
        System.out.println("\n--- Removing a Book ---");
        myLibrary.removeBook("978-0132350884"); 
        
    
        myLibrary.printCopyCounts();
    }
}