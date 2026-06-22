import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void displayBooks() {
        System.out.println("Library Catalog:");

        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);

            System.out.println((i + 1) + ". Title: \"" + book.getTitle() + "\", Author: \"" + book.getAuthor() + "\", Year: " + book.getPublicationYear());
        }
    }

    public void findBooksByAuthor(String author) {
        System.out.println("Books by Author \"" + author + "\":");

        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);

            if (book.getAuthor().equals(author)) {
                System.out.println("Title: \"" + book.getTitle() + "\", Year: " + book.getPublicationYear());
            }
        }
    }

    public void borrowBook(String title) {
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);

            if (book.getTitle().equals(title)) {
                books.remove(i);
                return;
            }
        }
    }

    public void returnBook(Book book) {
        books.add(book);
    }

    public boolean isBookAvailable(String title) {
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);

            if (book.getTitle().equals(title)) {
                return true;
            }
        }

        return false;
    }

    public double getAverageBookRating() {
        if (books.size() == 0) {
            return 0;
        }

        double total = 0;

        for (int i = 0; i < books.size(); i++) {
            total = total + books.get(i).getRating();
        }

        return total / books.size();
    }

    public Book getMostReviewedBook() {
        if (books.size() == 0) {
            return null;
        }

        Book mostReviewedBook = books.get(0);

        for (int i = 1; i < books.size(); i++) {
            Book book = books.get(i);

            if (book.getReviewCount() > mostReviewedBook.getReviewCount()) {
                mostReviewedBook = book;
            }
        }

        return mostReviewedBook;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(User user) {
        users.remove(user);
    }

    public User findUser(String name) {
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);

            if (user.getName().equals(name)) {
                return user;
            }
        }

        return null;
    }

    public void displayUsers() {
        System.out.println("Library Users:");

        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);

            System.out.println(user.getName() + ", age: " + user.getAge());
        }
    }

    public Book getBookByTitle(String title) {
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);

            if (book.getTitle().equals(title)) {
                return book;
            }
        }

        return null;
    }
}