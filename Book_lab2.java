class Book {
    int bookId;
    String title;
    String author;
    double price;
    static int bookCount = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        bookCount++;
    }

    void displayInfo() {
        System.out.println("ID: " + bookId + " | Title: " + title +
                           " | Author: " + author + " | Price: Rs." + price);
    }

    boolean search(int id) {
        return this.bookId == id;
    }

    boolean search(String title) {
        return this.title.equalsIgnoreCase(title);
    }

    Book costlierBook(Book other) {
        return (this.price >= other.price) ? this : other;
    }
}

public class Book_lab2 {
    public static void main(String[] args) {
        System.out.println("ABHIRAAM BHAT - WA007");
        Book b1 = new Book(101, "Java Complete Reference", "Herbert Schildt", 750.0);
        Book b2 = new Book(102, "Clean Code", "Robert C. Martin", 620.0);
        Book b3 = new Book(103, "Effective Java", "Joshua Bloch", 890.0);

        b1.displayInfo();
        b2.displayInfo();
        b3.displayInfo();

        System.out.println("\nTotal books created: " + Book.bookCount);

        System.out.println("Search ID 102 in b2: " + b2.search(102));
        System.out.println("Search Title 'Effective Java' in b3: " + b3.search("Effective Java"));

        Book costlier = b1.costlierBook(b3);
        System.out.println("\nCostlier between b1 and b3:");
        costlier.displayInfo();
    }
}