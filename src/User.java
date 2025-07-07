import java.util.ArrayList;
import java.util.List;

public class User {
    private int id;
    private String name;
    private List<String> borrowedIsbns;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedIsbns = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public List<String> getBorrowedIsbns() {
        return borrowedIsbns;
    }

    public void borrowBook(String isbn) {
        borrowedIsbns.add(isbn);
    }

    public void returnBook(String isbn) {
        borrowedIsbns.remove(isbn);
    }

    @Override
    public String toString() {
        return "[" + id + "] " + name;
    }
}
