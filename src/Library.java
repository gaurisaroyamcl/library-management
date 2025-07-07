import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addBook() {
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = sc.nextLine();
        if (findBookByISBN(isbn) != null) {
            System.out.println("Book with this ISBN already exists.");
            return;
        }
        System.out.print("Enter number of copies: ");
        int copies = sc.nextInt(); sc.nextLine();
        int id = books.size() + 1;
        books.add(new Book(id, title, author, isbn, copies));
        System.out.println("Book added successfully.");
    }

    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        for (Book book : books)
            System.out.println(book);
    }

    public void searchBooks() {
        System.out.print("Enter title or author to search: ");
        String keyword = sc.nextLine().toLowerCase();
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword) || book.getAuthor().toLowerCase().contains(keyword)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) System.out.println("No books found.");
    }

    public void deleteBookByISBN() {
        System.out.print("Enter ISBN to delete: ");
        String isbn = sc.nextLine();
        Book book = findBookByISBN(isbn);
        if (book != null) {
            books.remove(book);
            System.out.println("Book deleted.");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void updateCopies() {
        System.out.print("Enter ISBN of book to update: ");
        String isbn = sc.nextLine();
        Book book = findBookByISBN(isbn);
        if (book != null) {
            System.out.print("Enter new number of copies: ");
            int copies = sc.nextInt(); sc.nextLine();
            book.setCopiesAvailable(copies);
            System.out.println("Copies updated.");
        } else {
            System.out.println("Book not found.");
        }
    }
    public void addUser() {
        System.out.print("Enter user name: ");
        String name = sc.nextLine();
        int id = users.size() + 1;
        users.add(new User(id, name));
        System.out.println("User added with ID: " + id);
    }

    public void viewAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }
        for (User user : users)
            System.out.println(user);
    }

    public void searchUserById() {
        System.out.print("Enter user ID: ");
        int id = sc.nextInt(); sc.nextLine();
        User user = findUserById(id);
        if (user != null)
            System.out.println(user);
        else
            System.out.println("User not found.");
    }
    public void issueBook() {
        System.out.print("Enter user ID: ");
        int userId = sc.nextInt(); sc.nextLine();
        User user = findUserById(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter ISBN of book to issue: ");
        String isbn = sc.nextLine();
        Book book = findBookByISBN(isbn);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (book.getCopiesAvailable() <= 0) {
            System.out.println("No copies available.");
            return;
        }

        book.setCopiesAvailable(book.getCopiesAvailable() - 1);
        user.borrowBook(isbn);
        System.out.println("Book issued to " + user.getName());
    }

    public void returnBook() {
        System.out.print("Enter user ID: ");
        int userId = sc.nextInt(); sc.nextLine();
        User user = findUserById(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter ISBN of book to return: ");
        String isbn = sc.nextLine();
        Book book = findBookByISBN(isbn);
        if (book == null || !user.getBorrowedIsbns().contains(isbn)) {
            System.out.println("Invalid return.");
            return;
        }

        book.setCopiesAvailable(book.getCopiesAvailable() + 1);
        user.returnBook(isbn);
        System.out.println("Book returned.");
    }


    public void showIssuedBooksForUser() {
        System.out.print("Enter user ID: ");
        int userId = sc.nextInt(); sc.nextLine();
        User user = findUserById(userId);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        List<String> borrowedIsbns = user.getBorrowedIsbns();
        if (borrowedIsbns.isEmpty()) {
            System.out.println(user.getName() + " has no books issued.");
            return;
        }

        System.out.println("Books issued to " + user.getName() + ":");
        for (String isbn : borrowedIsbns) {
            Book book = findBookByISBN(isbn);
            if (book != null) {
                System.out.println("- " + book.getTitle() + " by " + book.getAuthor() + " (ISBN: " + isbn + ")");
            } else {
                System.out.println("- Book with ISBN " + isbn + " not found in records.");
            }
        }
    }

    private Book findBookByISBN(String isbn) {
        for (Book b : books)
            if (b.getIsbn().equals(isbn))
                return b;
        return null;
    }

    private User findUserById(int id) {
        for (User u : users)
            if (u.getId() == id)
                return u;
        return null;
    }
}

