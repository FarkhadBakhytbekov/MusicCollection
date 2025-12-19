import java.util.ArrayList;

public class MusicCollection {

    private String collectionName;
    private String owner;
    private ArrayList<Album> albums;


    public MusicCollection(String collectionName, String owner) {
        this.collectionName = collectionName;
        this.owner = owner;
        this.albums = new ArrayList<>();
    }


    public String getCollectionName() {
        return collectionName;
    }

    public void setCollectionName(String collectionName) {
        this.collectionName = collectionName;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }


    public void addAlbum(Album album) {
        albums.add(album);
    }

    public void printCollection() {
        System.out.println("Music Collection: " + collectionName);
        System.out.println("Owner: " + owner);

        for (Album album : albums) {
            album.addSong();
        }
    }
}

