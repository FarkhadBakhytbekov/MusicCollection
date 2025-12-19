public class Song {

    private String title;
    private String artist;
    private int duration; // in seconds
    private String genre;
    private int year;


    public Song(String title, String artist, int duration, String genre, int year) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.genre = genre;
        this.year = year;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }


    @Override
    public String toString() {
        return title + " by " + artist + " (" + year + ") - " + genre;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Song)) return false;
        Song other = (Song) obj;
        return title.equals(other.title) && artist.equals(other.artist);
    }
}
