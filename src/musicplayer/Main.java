package musicplayer;

import musicplayer.model.Song;
import musicplayer.model.Playlist;

//import musicplayer.service.MusicLibrary;
//import musicplayer.service.MusicPlayer;

public class Main {
    public static void main(String[] args) throws Exception {
        Song song1 = new Song("Somebody Told Me", "The Killers", "music/Somebody Told Me.mp3", false);
        Song song2 = new Song("Blinding Lights", "The Weekend", "music/Blinding Lights.mp3", false);

        Playlist playlist = new Playlist("My PLaylist");

        //MusicLibrary library = new MusicLibrary();
        //MusicPlayer player = new MusicPlayer();

        playlist.addSong(song1);
        playlist.addSong(song2);

        playlist.displaySongs();

        System.out.println("Shuffling..");

        playlist.shuffle();
        playlist.displaySongs();
    }
}
