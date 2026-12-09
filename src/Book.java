public class Book {
    private String title;
    private String author;
    private String id;
    private boolean isBorrowed = false;

public Book(String title, String author, String id) {
    this.title = title;
    this.author = author;
    this.id = id;
    this.isBorrowed = false;
}
public String getTitle() {return title;}
    public String getAuthor() {return author;}
    public String getId() {return id;}
    public boolean isBorrowed() {return isBorrowed;}

    public void setBorrowed(boolean isBorrowed) {this.isBorrowed = isBorrowed;}



    public String toString() {
    String status = isBorrowed ? "borrowed" : "unborrowed";
    return status;
    }
}