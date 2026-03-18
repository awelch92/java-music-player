package musicplayer.service;

import musicplayer.model.Song;
import musicplayer.model.Playlist;

import java.util.ArrayList;

public class MusicLibrary {
    private ArrayList<Song> songs;
    private ArrayList<Playlist> playlists;

    public MusicLibrary() {
        songs = new ArrayList<>();
        playlists = new ArrayList<>();
    }

    //Add a song to the library
    public void addSong(Song song) {
        songs.add(song);
    }

    //Get all songs
    public ArrayList<Song> getSongs() {
        return songs;
    }

    //Create a playlist 
    public void createPlaylist(String name) {
        playlists.add(new Playlist(name));
    }

    //Get playlists
    public ArrayList<Playlist> getPLaylists() {
        return playlists;
    }

    //Find song by title
    public Song findSongByTitle(String title) {
        for (Song song : songs) {
            if (song.getTitle().equalsIgnoreCase(title)) {
                return song;
            }
        }
        return null;
    }
}

