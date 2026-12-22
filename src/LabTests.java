public class LabTests {
    private static int passed = 0, failed = 0;
    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        Artist egor = new Artist("Egor", "Rap", 2021);
        Song song = new Song("Dota 2", egor, 185);


        check("Artist keeps valid name", egor.getName().equals("Egor"));            // 1 normal

        check("Duration 185 is 3:05", song.duration().equals("3:05"));              // 2

        song.play();
        check("Play adds one", song.getPlays() == 1);                       // 3



        Artist old = new Artist("Old", "Jazz", 1900);
        check("Year 1900 is kept", old.getDebutYear() == 1900);              // 4 boundary

        Song longSong = new Song("Long", egor, 3600);
        check("3600 seconds is kept", longSong.getSeconds() == 3600);         // 5

        Playlist big = new Playlist("Big", 100);
        check("Capacity 100 is kept", big.getCapacity() == 100);               // 6



        Artist bad = new Artist("", null, 1800);
        check("Name replaced", bad.getName().equals("Unknown artist"));             // 7 invalid cases

        Song badSong = new Song(null, null, -5);
        check("Seconds replaced", badSong.getSeconds() == 0);               // 8

        Playlist list = new Playlist("My list", 5);
        list.add(song);
        check("Same song is not added twice", !list.add(song));                     // 9



        Song[] copy = list.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", list.get(0) == song);              // 10 copy

        System.out.println(passed + " passed, " + failed + " failed");
    }
}