import java.util.*;

class Book {
    int id;
    String title, author;
    boolean issued = false;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }
}

public class Library {
    static Map<Integer, Book> books = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Add 2.Issue 3.Return 4.Available 5.Search 6.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                int id = sc.nextInt();
                sc.nextLine();
                String title = sc.nextLine();
                String author = sc.nextLine();
                books.put(id, new Book(id, title, author));
            }

            else if (ch == 2) {
                Book b = books.get(sc.nextInt());
                if (b != null && !b.issued) {
                    b.issued = true;
                    System.out.println("Book Issued");
                } else {
                    System.out.println("Not available");
                }
            }

            else if (ch == 3) {
                Book b = books.get(sc.nextInt());
                if (b != null && b.issued) {
                    b.issued = false;
                    System.out.println("Book Returned");
                }
            }

            else if (ch == 4) {
                for (Book b : books.values())
                    if (!b.issued)
                        System.out.println(b.id + " " + b.title);
            }

            else if (ch == 5) {
                sc.nextLine();
                String key = sc.nextLine().toLowerCase();
                for (Book b : books.values()) {
                    if (b.title.toLowerCase().contains(key) ||
                        b.author.toLowerCase().contains(key)) {
                        System.out.println(b.id + " " + b.title + " - " + b.author);
                    }
                }
            }

            else break;
        }
    }
}