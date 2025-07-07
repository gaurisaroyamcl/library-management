public class Book {
    private int id;
    private String title;
    private String author;
    private String isbn;
    private int copiesAvailable;

    public Book(int id, String title, String author, String isbn, int copiesAvailable) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.copiesAvailable = copiesAvailable;
    }

    public int getId() { return id; }

    public String getTitle() { return title; }

    public String getAuthor() { return author; }

    public String getIsbn() { return isbn; }

    public int getCopiesAvailable() { return copiesAvailable; }

    public void setCopiesAvailable(int copies) {
        this.copiesAvailable = copies;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " by " + author + " (ISBN: " + isbn + ", Copies: " + copiesAvailable + ")";
    }
}

