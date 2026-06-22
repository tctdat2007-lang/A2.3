public class LibraryMain {
    public static void main(String[] args) {
        Book book1 = new Book("Introduction to Java Programming", "John Smith", 2020);
        Book book2 = new Book("Data Structures and Algorithms", "Jane Doe", 2018);
        Book book3 = new Book("The Art of Fiction", "Alice Johnson", 2019);

        book1.setRating(4.5);
        book2.setRating(5.0);
        book3.setRating(4.0);

        book1.addReview("Useful book.");
        book2.addReview("Very clear explanations.");
        book2.addReview("Good for beginners.");
        book3.addReview("Interesting book.");

        Library library = new Library();

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        library.displayBooks();

        System.out.println();

        library.findBooksByAuthor("Jane Doe");

        System.out.println();

        System.out.println("Is \"Data Structures and Algorithms\" available? " + library.isBookAvailable("Data Structures and Algorithms"));

        library.borrowBook("Data Structures and Algorithms");

        System.out.println("Is \"Data Structures and Algorithms\" available after borrowing? " + library.isBookAvailable("Data Structures and Algorithms"));

        library.returnBook(book2);

        System.out.println("Is \"Data Structures and Algorithms\" available after returning? " + library.isBookAvailable("Data Structures and Algorithms"));

        System.out.println();

        System.out.println("Average book rating: " + library.getAverageBookRating());

        Book mostReviewedBook = library.getMostReviewedBook();

        if (mostReviewedBook != null) {
            System.out.println("Most reviewed book: " + mostReviewedBook.getTitle());
        }

        System.out.println();

        User user = new User("Dat", 18);
        library.addUser(user);
        library.displayUsers();

        System.out.println();

        user.borrowBook(library, "The Art of Fiction");
        user.displayBorrowedBooks();

        System.out.println();

        System.out.println("Is \"The Art of Fiction\" available after user borrowing? " + library.isBookAvailable("The Art of Fiction"));

        user.returnBook(library, book3);

        System.out.println("Is \"The Art of Fiction\" available after user returning? " + library.isBookAvailable("The Art of Fiction"));
    }
}