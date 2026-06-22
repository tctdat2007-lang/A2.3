import java.util.ArrayList;

public class User {
    private String name;
    private int age;
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void borrowBook(Library library, String title) {
        Book book = library.getBookByTitle(title);

        if (book != null) {
            borrowedBooks.add(book);
            library.borrowBook(title);
        }
    }

    public void returnBook(Library library, Book book) {
        borrowedBooks.remove(book);
        library.returnBook(book);
    }

    public void displayBorrowedBooks() {
        System.out.println(name + "'s borrowed books:");

        for (int i = 0; i < borrowedBooks.size(); i++) {
            Book book = borrowedBooks.get(i);

            System.out.println(book.getTitle());
        }
    }
}