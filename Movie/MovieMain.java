package Movie;

public class MovieMain {
   public static void main(String[] args) {
    Movie movie1 = new Movie("The lion king", "Jack", "Simba");

    movie1.addReview("10.1");
    movie1.addReview("9.1");
    
    movie1.getReviews();

   } 
}
