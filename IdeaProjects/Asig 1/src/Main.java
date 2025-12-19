public class Main {

    public static void main() {


        Song rhSong1 = new Song("Nude", "Radiohead", 255, "Alternative", 2007);
        Song rhSong2 = new Song("Reckoner", "Radiohead", 290, "Alternative", 2007);

        Song rhcpSong1 = new Song("Californication", "Red Hot Chili Peppers", 330, "Rock", 1999);
        Song rhcpSong2 = new Song("Scar Tissue", "Red Hot Chili Peppers", 215, "Rock", 1999);


        System.out.println("rhSong1 equals rhSong2? " + rhSong1.equals(rhSong2));
        System.out.println("rhcpSong1 equals rhcpSong2? " + rhcpSong1.equals(rhcpSong2));
        System.out.println();


        Album rhAlbum = new Album("In Rainbows", "Radiohead", 2007);
        rhAlbum.addSong(rhSong1);
        rhAlbum.addSong(rhSong2);

        Album rhcpAlbum = new Album("Californication", "Red Hot Chili Peppers", 1999);
        rhcpAlbum.addSong(rhcpSong1);
        rhcpAlbum.addSong(rhcpSong2);


        System.out.println("rhAlbum equals rhcpAlbum? " + rhAlbum.equals(rhcpAlbum));
        System.out.println();


        MusicCollection myCollection = new MusicCollection("Farkhad's Favorites", "Farkhad");
        myCollection.addAlbum(rhAlbum);
        myCollection.addAlbum(rhcpAlbum);


        myCollection.printCollection();


        MusicCollection anotherCollection = new MusicCollection("Other Collection", "Alice");
        anotherCollection.addAlbum(rhAlbum);

        System.out.println();
        System.out.println("myCollection has same albums as anotherCollection? "
                + myCollection.equals(anotherCollection));



        Artist radiohead = new Artist("Radiohead", "UK");

        Album inRainbows = new Album("In Rainbows", "Radiohead", 2007);
        inRainbows.addSong(new Song("Nude", "Radiohead", 255, "Alternative", 2007));
        inRainbows.addSong(new Song("Reckoner", "Radiohead", 290, "Alternative", 2007));
        inRainbows.addSong(new Song("All I Need", "Radiohead", 230, "Alternative", 2007));

        Album okComputer = new Album("OK Computer", "Radiohead", 1997);
        okComputer.addSong(new Song("Paranoid Android", "Radiohead", 380, "Alternative", 1997));
        okComputer.addSong(new Song("Karma Police", "Radiohead", 260, "Alternative", 1997));

        radiohead.addAlbum(inRainbows);
        radiohead.addAlbum(okComputer);


        Artist rhcp = new Artist("Red Hot Chili Peppers", "USA");

        Album californication = new Album("Californication", "Red Hot Chili Peppers", 1999);
        californication.addSong(new Song("Scar Tissue", "RHCP", 215, "Funk Rock", 1999));
        californication.addSong(new Song("Otherside", "RHCP", 250, "Funk Rock", 1999));

        Album stadiumArcadium = new Album("Stadium Arcadium", "Red Hot Chili Peppers", 2006);
        stadiumArcadium.addSong(new Song("Dani California", "RHCP", 260, "Funk Rock", 2006));
        stadiumArcadium.addSong(new Song("Snow (Hey Oh)", "RHCP", 320, "Funk Rock", 2006));

        rhcp.addAlbum(californication);
        rhcp.addAlbum(stadiumArcadium);




        myCollection.addAlbum(inRainbows);
        myCollection.addAlbum(okComputer);
        myCollection.addAlbum(californication);
        myCollection.addAlbum(stadiumArcadium);


        System.out.println("=== ARTISTS ===");
        radiohead.printArtistInfo();
        System.out.println();
        rhcp.printArtistInfo();
        System.out.println();

        System.out.println("=== MUSIC COLLECTION ===");
        myCollection.printCollection();

        System.out.println("rhSong1 equals rhSong2? " + rhSong1.equals(rhSong2));
        System.out.println("rhAlbum equals rhcpAlbum? " + inRainbows.equals(californication));

        System.out.println("myCollection has same albums as anotherCollection? "
                + myCollection.equals(anotherCollection));




    }
}





