package MusicLibrary;

public class MusicLibraryMain {
  public static void main(String[] args) {
    MusicLibrary library = new MusicLibrary();

    Song s1 = new Song("Shape of You", "Ed Sheeran");
    Song s2 = new Song("Blinding Lights", "The Weeknd");
    Song s3 = new Song("Levitating", "Dua Lipa");

    library.addSong(s1);
    library.addSong(s2);
    library.addSong(s3);

    library.displaySongs();

    library.playRandomSong();

    library.removeSong("Blinding Lights");

    library.displaySongs();

    library.playRandomSong();
  }
}
