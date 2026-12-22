public class Main {

    public static void main(String[] args) {
        Artist egor = new Artist("Egor", "Rap", 2021);  //2 artists and at least 4 songs; two songs by the same artist object; one song titled with your name;

        Song dota2 = new Song("Dota 2", egor, 139);
        Song sigma = new Song("Egor", egor, 213);

        Artist bro = new Artist("Bro228", "Pop", 2025);

        Song yourbro = new Song("Your bro", bro, 86);
        Song helloworld = new Song("Hello World", bro, 67);


        Artist badArtist = new Artist(null, "", 1800);  //one invalid artist and one invalid song, printed;
        Song badSong = new Song("  ", null, -5);
        System.out.println(badArtist);
        System.out.println(badSong + "\n");


        Playlist p1 = new Playlist("Super Playlist", 5);   //two playlists that share one song object; playAll() at least 3 times, some likes, printReport();
        p1.add(dota2);
        p1.add(sigma);

        Playlist p2 = new Playlist("Super Puper Playlist", 5);
        p2.add(sigma);
        p2.add(yourbro);
        p2.add(helloworld);

        p1.playAll();
        p1.playAll();
        p2.playAll();

        sigma.like();
        sigma.like();
        yourbro.like();

        p1.printReport();
        System.out.println();
        p2.printReport();
        System.out.println();


        System.out.println("Egor plays in p1: " + p1.get(1).getPlays());    //proof that the shared song has the same plays in both playlists;
        System.out.println("Egor plays in p2: " + p2.get(0).getPlays());
        System.out.println("Same object: " + (p1.get(1) == p2.get(0)));
        System.out.println();


        System.out.println("Most played in p2: " + p2.mostPlayed());
        System.out.println();

        System.out.println("Move up: " + p2.moveUp(2));
        p2.printReport();
        System.out.println();

        System.out.println("Removed: " + p2.remove(0));
        p2.printReport();
        System.out.println();


        Song[] copy = p1.getSongs();    //proof that getSongs() returns a copy
        copy[0] = null;
        System.out.println("In copy: " + copy[0]);
        System.out.println("In playlist: " + p1.get(0));
    }
}