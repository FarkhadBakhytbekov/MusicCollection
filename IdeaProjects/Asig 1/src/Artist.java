import java.util.ArrayList;

public class Artist {


    private String name;
    private String country;
    private ArrayList<Album> albums;


    public Artist(String name, String country) {
        this.name = name;
        this.country = country;
        this.albums = new ArrayList<>();
    }


    public void addAlbum(Album album) {
        albums.add(album);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public ArrayList<Album> getAlbums() {
        return albums;
    }


    public void printArtistInfo() {
        System.out.println("Artist: " + name + " (" + country + ")");
        System.out.println("Albums:");
        for (Album album : albums) {
            System.out.println("  - " + album.getTitle() + " (" + album.getReleaseYear() + ")");
        }
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Artist)) return false;
        Artist other = (Artist) obj;
        return this.name.equals(other.name);
    }
}
