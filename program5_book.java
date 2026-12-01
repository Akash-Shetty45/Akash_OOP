class Book {
    int bookID;
    String title;
    String author;
    double price;

    static int count = 0;

    Book(int bookID, String title, String author, double price) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.price = price;
        count++;
    }

    void display() {
        System.out.println("Book ID : " + bookID);
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : " + price);
    }

    void search(int id) {
        if (bookID == id) {
            System.out.println("Book Found");
            display();
        }
    }

    void search(String name) {
        if (title.equalsIgnoreCase(name)) {
            System.out.println("Book Found");
            this.display();
        }
    }

    Book costlier(Book b) {
        if (price > b.price)
            return this;
        else
            return b;
    }
}

public class program5_book {
    public static void main(String[] args) {

        Book b1 = new Book(101, "INCEPTOIN", "CHRISTOPER NOLAN", 700);
        Book b2 = new Book(102, "A", "UPENDRA", 1000);
        Book b3 = new Book(103, "NUCLEAR BOOM", "OPPENHEIMER", 800);

        System.out.println("--- Book Details ---");

        b1.display();
        System.out.println();

        b2.display();
        System.out.println();

        b3.display();

        System.out.println("\nTotal number of books: " + Book.count);

        System.out.println("\n--- Search by Book ID ---");
        b1.search(101);
        b2.search(105);
        b3.search(102);

        System.out.println("\n--- Search by Title ---");
        b1.search("INCEPTION");
        b2.search("A");
        b3.search("A");

        Book expensive = b1.costlier(b2);
        expensive = expensive.costlier(b3);

        System.out.println("\n--- Costlier Book ---");
        expensive.display();
    }
} 