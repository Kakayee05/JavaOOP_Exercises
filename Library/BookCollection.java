package Library;

import java.util.ArrayList;

class Books {
  private String title;
  private String author;
  private String isbn;

  public Books(String title, String author, String isbn) {
    this.title = title;
    this.author = author;
    this.isbn = isbn;
  }

  public String getIsbn() {
    return isbn;
  }

  public String toString() {
    return "Title: " + title + " Author: " + author + " isbn: " + isbn;
  }
}

public class BookCollection {
  private ArrayList<Books> books;

  public BookCollection() {
    this.books = new ArrayList<>();
  }

  public void addBook(Books book) {
    books.add(book);
    System.out.println("Book added! " + book.toString());
  }

  public void removeBook(Books book) {
    books.remove(book);
    System.out.println("Book removed: " + book.toString());
  }

  public void displayBooks() {
    if (books.isEmpty()) {
      System.out.println("The collection of books is empty");
    } else {
      System.out.println("\n--- Current Book Collection (" + books.size() + " Total) ---");
      for (int i = 0; i < books.size(); i++) {
        System.out.println("Book " + (i + 1) + ": " + books.get(i).toString());
      }
      System.out.println("-------------------------------------------------");
    }
  }
}