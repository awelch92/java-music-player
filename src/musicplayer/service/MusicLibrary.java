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
    public ArrayList<Song> getAllSongs() {
        return songs;
    }

    //Create a playlist 
    public void createPlaylist(String name) {
        playlists.add(new Playlist(name));
    }

    //Get playlists
    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }

    public Playlist getPlaylistByName(String name) {
        for (Playlist playlist : playlists) {
            if (playlist.getName().equalsIgnoreCase(name)) {
                return playlist;
            }
        }
        return null;
    }

    public ArrayList<Song> getFavorites() {
        ArrayList<Song> favorites = new ArrayList<>();
        for (Song song : songs) {
            if (song.isFavorite()) {
                favorites.add(song);
            }
        }
        return favorites;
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

