package Library;
public class LibraryMain {
  public static void main(String[] args) {
    BookCollection bookCollection = new BookCollection();

    Books book1 = new Books("The Secret Garden", "Frances Hodgson Burnett", "978-0147514050");
    Books book2 = new Books("Brave New World", "Aldous Huxley", "978-0060850523");
    Books book3 = new Books("Moby Dick", "Herman Melville", "978-1503280789");

    bookCollection.addBook(book1);
    bookCollection.addBook(book2);
    bookCollection.addBook(book3);
    bookCollection.displayBooks();

    bookCollection.removeBook(book1);
    bookCollection.displayBooks();

  }
}
