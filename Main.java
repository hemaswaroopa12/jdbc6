
public class Main {

    public static void main(String[] args) {

        LibraryDAO dao = new LibraryDAO();

        Book b1 = new Book(
            101, "Java Programming", "James Gosling", 5
        );

        Book b2 = new Book(
            102, "Python Programming", "Guido van Rossum", 3
        );

        Book b3 = new Book(
            103, "Database Management", "Raghu Ramakrishnan", 2
        );

        Book b4 = new Book(
            104, "Data Structures", "Mark Allen Weiss", 0
        );

        System.out.println("Adding Books:");

        dao.addBook(b1);
        dao.addBook(b2);
        dao.addBook(b3);
        dao.addBook(b4);

        LibraryMember m1 = new StudentMember(
            201, "Rahul"
        );

        LibraryMember m2 = new FacultyMember(
            202, "Priya"
        );

        System.out.println("\nRegistering Members:");

        dao.registerMember(m1);
        dao.registerMember(m2);


        System.out.println("\nAll Books:");

        dao.displayBooks();

   
        System.out.println("\nSearching Book:");

        dao.searchBook(101);

       
        System.out.println("\nIssuing Book:");

        dao.issueBook(101);

        System.out.println("\nReturning Book:");

        dao.returnBook(102);

        System.out.println("\nAvailable Books:");

        dao.displayAvailableBooks();
    }
}
