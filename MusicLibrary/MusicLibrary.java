package MusicLibrary;

import java.util.ArrayList;
import java.util.Random;

class Song {
  private String title;
  private String artist;

  public Song(String title, String artist) {
    this.title = title;
    this.artist = artist;
  }

  public String getTitle() {
    return title;
  }

  public String getArtist() {
    return artist;
  }
}

public class MusicLibrary {
  private ArrayList<Song> songs = new ArrayList<>();

  public void addSong(Song song) {
    songs.add(song);
    System.out.println("Added song: " + song.getTitle() + " by " + song.getArtist());
  }

  public void removeSong(String title) {
    for (Song s : songs) {
      if (s.getTitle().equalsIgnoreCase(title)) {
        songs.remove(s);
        System.out.println("Removed song: " + title);
        return;
      }
    }
    System.out.println("Song not found: " + title);
  }

  public void playRandomSong() {
    if (songs.isEmpty()) {
      System.out.println("No songs available to play.");
      return;
    }
    Random random = new Random();
    Song randomSong = songs.get(random.nextInt(songs.size()));
    System.out.println("Now playing: " + randomSong.getTitle() + " by " + randomSong.getArtist());
  }

  public void displaySongs() {
    if (songs.isEmpty()) {
      System.out.println("No songs in the library.");
      return;
    }
    System.out.println("\nMusic Library:");
    for (Song s : songs) {
      System.out.println("- " + s.getTitle() + " by " + s.getArtist());
    }
  }
}