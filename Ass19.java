import java.util.*;

abstract class Publication {
    private int noOfPages;
    private double price;
    private String publisherName;

   
    public Publication(int noOfPages, double price, String publisherName) {
        this.noOfPages = noOfPages;
        this.price = price;
        this.publisherName = publisherName;
    }

   
    public int getNoOfPages() { return noOfPages; }
    public double getPrice() { return price; }
    public String getPublisherName() { return publisherName; }

   
    public void setNoOfPages(int noOfPages) { this.noOfPages = noOfPages; }
    public void setPrice(double price) { this.price = price; }
    public void setPublisherName(String publisherName) { this.publisherName = publisherName; }

    // Abstract method to be implemented by subclasses
    public abstract void printDetails();
}

// Subclass 1: Book
class Book extends Publication {
    private String title;
    private String author;

    public Book(int noOfPages, double price, String publisherName, String title, String author) {
        super(noOfPages, price, publisherName); 
        this.title = title;
        this.author = author;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }

    
    public void printDetails() {
        System.out.println("Type: Book");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Publisher: " + getPublisherName());
        System.out.println("Pages: " + getNoOfPages());
        System.out.println("Price: $" + getPrice());
        System.out.println("-------------------------");
    }
}

// Subclass 2: Journal
class Journal extends Publication {
    private String journalName;
    private int volumeNumber;

    public Journal(int noOfPages, double price, String publisherName, String journalName, int volumeNumber) {
        super(noOfPages, price, publisherName);
        this.journalName = journalName;
        this.volumeNumber = volumeNumber;
    }

    public String getJournalName() { return journalName; }
    public int getVolumeNumber() { return volumeNumber; }

    
    public void printDetails() {
        System.out.println("Type: Journal");
        System.out.println("Journal Name: " + journalName);
        System.out.println("Volume: " + volumeNumber);
        System.out.println("Publisher: " + getPublisherName());
        System.out.println("Pages: " + getNoOfPages());
        System.out.println("Price: $" + getPrice());
        System.out.println("-------------------------");
    }
}


class Library {
    private List<Publication> publications;

    public Library() {
        this.publications = new ArrayList<>();
    }

    public void addPublication(Publication p) {
        publications.add(p);
    }

    public void printAllPublications() {
        System.out.println("=== Library Collection ===");
        for (Publication p : publications) {     // polymorphism in action
            p.printDetails();
        }
    }
}
public class Ass19 {
    public static void main(String[] args) {
        Library myLibrary = new Library();

       
        Book book1 = new Book(350, 29.99, "TechPress", "Core Java Fundamentals", "Cay S. Horstmann");
        Book book2 = new Book(460, 35.50, "CodeBooks", "Clean Architecture", "Robert C. Martin");
        Book book3 = new Book(210, 19.99, "AlgoPublishers", "Grokking Algorithms", "Aditya Bhargava");

        
        Journal journal1 = new Journal(120, 15.00, "IEEE", "IEEE Software", 45);
        Journal journal2 = new Journal(85, 12.50, "ACM", "Communications of the ACM", 64);

        
        myLibrary.addPublication(book1);
        myLibrary.addPublication(book2);
        myLibrary.addPublication(book3);
        myLibrary.addPublication(journal1);
        myLibrary.addPublication(journal2);

        
        myLibrary.printAllPublications();
    }
}
