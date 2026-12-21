import java.util.*;

public class LibraryManagementSystem {
    static class Book {
        final String isbn, title, author;
        int total;
        final Set<String> borrowers = new LinkedHashSet<>();

        Book(String isbn, String title, String author, int total) {
            this.isbn = isbn; this.title = title; this.author = author; this.total = total;
        }
        int available() { return total - borrowers.size(); }
    }

    static class Library {
        private final Map<String, Book> books = new LinkedHashMap<>();

        String add(String isbn, String title, String author, int copies) {
            if (isbn.isEmpty() || copies < 1) return "ISBN is required and copies must be at least 1.";
            Book b = books.get(isbn);
            if (b != null) { b.total += copies; return "Added copies of " + b.title; }
            if (title.isEmpty() || author.isEmpty()) return "Title and author are required.";
            books.put(isbn, new Book(isbn, title, author, copies));
            return "Book added.";
        }
        String remove(String isbn) {
            Book b = books.get(isbn);
            if (b == null) return "Book not found.";
            if (!b.borrowers.isEmpty()) return "Cannot remove: copies are still on loan.";
            books.remove(isbn);
            return "Book removed.";
        }
        String borrow(String isbn, String member) {
            Book b = books.get(isbn);
            if (b == null) return "Book not found.";
            if (member.isEmpty()) return "Member name is required.";
            if (b.borrowers.contains(member)) return member + " already has this book.";
            if (b.available() == 0) return "No copies available.";
            b.borrowers.add(member);
            return member + " borrowed " + b.title;
        }
        String giveBack(String isbn, String member) {
            Book b = books.get(isbn);
            if (b == null) return "Book not found.";
            return b.borrowers.remove(member) ? "Returned. Thank you!" : "No such loan.";
        }
        void show(String query) {
            String q = query.toLowerCase();
            boolean found = false;
            for (Book b : books.values()) {
                if (!(b.isbn + " " + b.title + " " + b.author).toLowerCase().contains(q)) continue;
                found = true;
                System.out.printf("%s | %s by %s | %d/%d available | borrowed by: %s%n",
                        b.isbn, b.title, b.author, b.available(), b.total,
                        b.borrowers.isEmpty() ? "-" : String.join(", ", b.borrowers));
            }
            if (!found) System.out.println("No books found.");
        }
    }

    static final Scanner in = new Scanner(System.in);

    static String ask(String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) System.exit(0);
        return in.nextLine().trim();
    }
    static int askInt(String prompt) {
        try { return Integer.parseInt(ask(prompt)); }
        catch (NumberFormatException e) { return -1; }
    }

    public static void main(String[] args) {
        Library lib = new Library();
        lib.add("101", "Clean Code", "Robert C. Martin", 3);
        lib.add("102", "Effective Java", "Joshua Bloch", 2);
        while (true) {
            System.out.println("\n1.Inventory 2.Search 3.Add 4.Remove 5.Borrow 6.Return 0.Exit");
            switch (ask("Choice: ")) {
                case "1" -> lib.show("");
                case "2" -> lib.show(ask("Search: "));
                case "3" -> System.out.println(lib.add(ask("ISBN: "), ask("Title: "), ask("Author: "), askInt("Copies: ")));
                case "4" -> System.out.println(lib.remove(ask("ISBN: ")));
                case "5" -> System.out.println(lib.borrow(ask("ISBN: "), ask("Member: ")));
                case "6" -> System.out.println(lib.giveBack(ask("ISBN: "), ask("Member: ")));
                case "0" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}