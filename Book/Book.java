package Book;

import java.util.ArrayList;

public class Book {
  private String title;
  private String author;
  private String isbn;

  private static ArrayList<Book> books = new ArrayList<>();

  public Book(String title, String author, String isbn) {
    this.title = title;
    this.author = author;
    this.isbn = isbn;
  }

  public static void addBook(Book book) {
    books.add(book);
    System.out.println("Successfully added the book " + book.title);
  }

  public static void removeBook(String getisbn) {
    for (Book book : books) {
      if (book.isbn.equals(getisbn)) {
        books.remove(book);
        System.out.println("Book remove: " + book.title);
        return;
      }
    }
    System.out.println("Book isbn " + getisbn + " is not exist the the books!");
  }

  public static void displayBooks() {
    if (books.isEmpty()) {
      System.out.println("No books in the collection.");
    } else {
      System.out.println("Book Collection:");
      for (Book book : books) {
        System.out.println("- " + book.title + " by " + book.author + " (ISBN: " + book.isbn + ")");
      }
    }
  }


}
