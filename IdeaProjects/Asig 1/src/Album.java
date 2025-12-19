import java.util.ArrayList;

public class Album {


    private String title;
    private String artistName;  // Could also link to Artist object
    private int releaseYear;
    private ArrayList<Song> songs;


    public Album(String title, String artistName, int releaseYear) {
        this.title = title;
        this.artistName = artistName;
        this.releaseYear = releaseYear;
        this.songs = new ArrayList<>();
    }


    public void addSong(Song song) {
        songs.add(song);
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public ArrayList<Song> getSongs() {
        return songs;
    }


    public void printAlbumInfo() {
        System.out.println("Album: " + title + " by " + artistName + " (" + releaseYear + ")");
        System.out.println("Songs:");
        for (Song song : songs) {
            System.out.println("  - " + song.getTitle() + " (" + song.getDuration() + "s, " + song.getGenre() + ")");
        }
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Album)) return false;
        Album other = (Album) obj;
        return this.title.equals(other.title) && this.artistName.equals(other.artistName);
    }

    public void addSong() {
    }
}

