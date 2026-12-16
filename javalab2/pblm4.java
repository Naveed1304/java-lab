import java.util.ArrayList;

class Book {
    String isbn, title, author;
    double price;

    Book(String i, String t, String a, double p) {
        isbn = i;
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.println(isbn + " " + title + " " + author + " " + price);
    }
}

public class pblm4
 {
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();

        books.add(new Book("B101", "Java", "James", 500));
        books.add(new Book("B102", "C++", "Bjarne", 600));

        String newISBN = "B103";
        boolean exists = false;

        for (Book b : books) {
            if (b.isbn.equals(newISBN))
                exists = true;
        }

        if (!exists)
            books.add(new Book("B103", "Python", "Guido", 700));

        System.out.println("Searching Book:");

        for (Book b : books) {
            if (b.isbn.equals("B102"))
                b.display();
        }

        books.removeIf(b -> b.isbn.equals("B101"));

        System.out.println("\nRemaining Books:");

        for (Book b : books) {
            b.display();
        }
    }
}

