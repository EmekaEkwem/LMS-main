import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added Successfully");
    }
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("Library is empty");
            return;
        }
        System.out.println("Library Inventory:");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void borrowBook(String id) {
        for (Book book : books) {
            if (book.getId().equals(id)) {
                if (!book.isBorrowed()) {
                    book.setBorrowed(true);
                    System.out.println("Book borrowed Successfully: " + book.getTitle());
                } else {
                    System.out.println("Book already borrowed");
                }
                return;
            }
        }
    }

    public void returnBook(String id) {
        for (Book book : books) {
            if (book.getId().equals(id)) {
                book.setBorrowed(false);
                System.out.println("Book returned Successfully: " + book.getTitle());
                return;
            }
        }
    }

    public void addMember(String name) {
        members.add(new Member(name));
        System.out.println("Member added Successfully: " + name);
    }

    public void searchBook(String id) {
        for (Book book : books) {
            if (book.getId().equals(id)) {
                System.out.println("Found: " + book);
                return;
            }
        }
        System.out.println("Book not found");
    }
}