package musicplayer;

import musicplayer.model.Song;
import musicplayer.model.Playlist;
import java.util.Scanner;

import musicplayer.service.MusicLibrary;
import musicplayer.service.MusicPlayer;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        MusicLibrary library = new MusicLibrary();
        MusicPlayer player = new MusicPlayer();

        //Seed data (temporary)
        library.addSong(new Song("Somebody Told Me", "The Killers", "music/Somebody Told Me.mp3", false));
        library.addSong(new Song("Blinding Lights", "The Weekend", "music/Blinding Lights.mp3", false));

        boolean running = true;

        while (running) {
            System.out.println("\n=== Music App Menu==");
            System.out.println("1. View All Songs");
            System.out.println("2. Create playlist");
            System.out.println("3. Add song to playlist");
            System.out.println("4. Play playlist");
            System.out.println("5. Next song");
            System.out.println("6. Previous song");
            System.out.println("7. Shuffle playlist");
            System.out.println("8. Mark favorite");
            System.out.println("9. View favorites");
            System.out.println("0. Exit");

            System.out.println("Chose and option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); //clear buffer

            switch (choice) {
                case 1:
                    for (Song song : library.getAllSongs()) {
                        System.out.println(song);
                    }
                    break;

                case 2:
                    System.out.println("Enter playlist name: ");
                    String name = scanner.nextLine();
                    library.createPlaylist(name);
                    System.out.println("Playlist " + name + " created");
                    break;
                
                case 3: 
                    System.out.println("Enter playlist name: ");
                    String pname = scanner.nextLine();

                    Playlist playlist = library.getPlaylistByName(pname);

                    if (playlist == null) {
                        System.out.println("Playlsit not found.");
                        break;
                    }

                    //Show songs
                    for (int i = 0; i < library.getAllSongs().size(); i++) {
                        System.out.println((i + ": " + library.getAllSongs().get(i).getTitle()));
                    }

                    System.out.println("Select song index: ");
                    int songIndex = scanner.nextInt();

                    playlist.addSong(library.getAllSongs().get(songIndex));
                    System.out.println("Song Added.");
                    break;

                case 4:
                    System.out.println("Enter Playlsit name: ");
                    String playName = scanner.nextLine();

                    Playlist playList = library.getPlaylistByName(playName);

                    if (playList != null) {
                        player.loadPlaylist(playList.getSongs()); //load songs
                        player.play(); //then play
                    } else {
                        System.out.println("Playlist not found.");
                    }
                    break;
                
                case 5:
                    player.next();
                    break;
                
                case 6:
                    player.previous();
                    break;
                
                case 7:
                    System.out.println("Enter Playlist name: ");
                    String shuffleName = scanner.nextLine();

                    Playlist shuffleList = library.getPlaylistByName(shuffleName);

                    if (shuffleList != null) {
                        shuffleList.shuffle();
                        System.out.println("Playlist shuffled.");
                    }
                    break;
                
                case 8: 
                    for (int i = 0; i < library.getAllSongs().size(); i++) {
                        System.out.println(i + ": " + library.getAllSongs().get(i).getTitle());
                    }

                    System.out.println("Select song index");
                    int favIndex = scanner.nextInt();

                    library.getAllSongs().get(favIndex).setFavorite(true);
                    System.out.println("Marked as favorite");
                    break;
                
                case 9:
                    for (Song song : library.getFavorites()) {
                        System.out.println(song);
                    }
                    break;

                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                
                default:
                    System.out.println("Invalid option.");
            }   
        }
        scanner.close();
    }
}
