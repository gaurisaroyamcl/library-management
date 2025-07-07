import java.util.Scanner;

public class Main {
    public static boolean adminLogin(Scanner sc) {
        System.out.print("Enter admin username: ");
        String username = sc.nextLine();
        System.out.print("Enter admin password: ");
        String password = sc.nextLine();
        return username.equals("admin") && password.equals("admin123");
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!adminLogin(sc)) {
            System.out.println("Invalid credentials. Exiting...");
            return;
        }

        Library lib = new Library();
        while (true) {
            System.out.println("                      ");
            System.out.println(" LIBRARY SYSTEM MENU:");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Delete Book by ISBN");
            System.out.println("5. Update Book Copies");
            System.out.println("6. Add User");
            System.out.println("7. View All Users");
            System.out.println("8. Search User by ID");
            System.out.println("9. Issue Book");
            System.out.println("10. Return Book");
            System.out.println("11. Show Issued Books for User");
            System.out.println("12. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1" -> lib.addBook();
                case "2" -> lib.viewAllBooks();
                case "3" -> lib.searchBooks();
                case "4" -> lib.deleteBookByISBN();
                case "5" -> lib.updateCopies();
                case "6" -> lib.addUser();
                case "7" -> lib.viewAllUsers();
                case "8" -> lib.searchUserById();
                case "9" -> lib.issueBook();
                case "10" -> lib.returnBook();
                case "11" -> lib.showIssuedBooksForUser();
                case "12" -> {
                    System.out.println("Thanks for using the Library System!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
