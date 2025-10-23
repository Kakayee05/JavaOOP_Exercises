package Movie;

import java.util.ArrayList;

public class Movie {
  private String title;
  private String director;
  private String actor;
  private ArrayList<String> reviews;

  public Movie(String title, String director, String actor) {
    this.title = title;
    this.director = director;
    this.actor = actor;
    this.reviews = new ArrayList<>();
  }

  public void addReview(String review) {
    reviews.add(review);
  }

  public void getReviews() {
    if (reviews.isEmpty()) {
      System.out.println("No revies yet!");
    } else {
      System.out.println("Movie Review for movie " + title);
      for (String review : reviews) {
        System.out.println("Review - " + review);
      }
    }

  }

}
