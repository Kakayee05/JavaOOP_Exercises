package Book;

public class BookMain {
  public static void main(String[] args) {
    Book b1 = new Book("Harry Potter", "J.K. Rowling", "12345");
    Book b2 = new Book("The Hobbit", "J.R.R. Tolkien", "67890");

    Book.addBook(b1);
    Book.addBook(b2);

    Book.displayBooks();

    Book.removeBook("12345");

    Book.displayBooks();
  }
}
