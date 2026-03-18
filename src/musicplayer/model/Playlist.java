package musicplayer.model;
import java.util.ArrayList;
import java.util.Collections;

public class Playlist {
    private String name;
    private ArrayList<Song> songs;

    public Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    //Add song
    public void addSong(Song song) {
        this.songs.add(song);
    }

    //Remove song
    public void removeSong(Song song) {
        songs.remove(song);
    }

    //Shuffle playlist
    public void shuffle() {
        Collections.shuffle(songs);
    }

    //Display songs
    public void displaySongs() {
        for (Song song : songs) {
            System.out.println(song);
        }
    }

    //Getter
    public String getName() {
        return name;
    }

    public ArrayList<Song> getSongs() {
        return songs;
    }
}

