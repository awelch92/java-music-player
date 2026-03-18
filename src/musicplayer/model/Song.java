package musicplayer.model;

public class Song {
    private String title;
    private String artist;
    private String filePath;
    boolean favorite;

    //Constructor
    public Song(String title, String artist, String filePath, Boolean favorite) {
        this.title = title;
        this.artist = artist;
        this.filePath = filePath;
        this.favorite = false;
    }
    //Getters
    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getFilePath() {
        return filePath;
    }

    public boolean isFavorite() {
        return favorite;
    }

    //Set favorite
    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    //Display song info
    public String toString() {
        return title + "-" + artist;
    }


}
