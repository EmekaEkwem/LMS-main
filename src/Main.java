import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Add Member");
            System.out.println("6. Search Book");
            System.out.println("7. Exit");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Enter Book ID");
                    String id = scanner.nextLine();
                    System.out.println("Enter Book Name");
                    String title = scanner.nextLine();
                    System.out.println("Enter Book Author");
                    String author = scanner.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;

                case "2":
                    System.out.println("Display Books");
                    String displayBook = scanner. nextLine();
                    library.displayBooks();
                    break;

                case "3":
                    System.out.println("Enter Book ID to Borrow:");
                    String borrowID = scanner.nextLine();
                    library.borrowBook(borrowID);
                    break;

                case "4":
                    System.out.println("Enter Book ID to Return:");
                    String returnID = scanner.nextLine();
                    library.returnBook(returnID);
                    break;

                case "5":
                    System.out.println("Enter Member name to Add:");
                    String addName = scanner.nextLine();
                    library.addMember(addName);
                    break;

                case "6":
                    System.out.println("Enter Book ID to Search:");
                    String searchID = scanner.nextLine();
                    library.searchBook(searchID);
                    break;

                case "7":
                    System.out.println("Exiting Program, Goodbye!:");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Wrong choice, please try again");


            }


        }
    }
}