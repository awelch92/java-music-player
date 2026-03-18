package musicplayer.service;

import musicplayer.model.Song;

import java.util.List;

public class MusicPlayer {
    private List<Song> currentPlaylist;
    private int currentIndex;

    public MusicPlayer() {
        currentIndex = 0;
    }

    //Load a playlist
    public void loadPlaylist(List<Song> songs) {
        this.currentPlaylist = songs;
        currentIndex = 0;
    }

    //Play current song
    public void play() {
        if (currentPlaylist == null || currentPlaylist.isEmpty()) {
            System.out.println("No songs loaded.");
            return;
        }
        Song song = currentPlaylist.get(currentIndex);
        System.out.println("Now Playing: " + song);
    }

    //Next Song
    public void next() {
        if (currentPlaylist == null || currentPlaylist.isEmpty()) return;

        currentIndex++;

        if (currentIndex >= currentPlaylist.size()) {
            currentIndex = 0;
        }

        play();
    }

    //Previous song
    public void previous() {
        if (currentPlaylist == null) return;

        currentIndex--;

        if (currentIndex < 0) {
            currentIndex = currentPlaylist.size() - 1;
        }

        play();
    }
}
