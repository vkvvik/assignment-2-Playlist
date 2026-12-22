public class Artist {

    private final String name;
    private final String genre;
    private final int debutYear;

    public Artist(String name, String genre, int debutYear) {
        if(name == null || name.isBlank())
            this.name = "Unknown artist";
        else
            this.name = name;

        if(genre==null || genre.isBlank())
            this.genre = "other";
        else
            this.genre = genre;

        if(debutYear<1900 || debutYear>2026)
            this.debutYear = 0;
        else
            this.debutYear = debutYear;
    }

    public String getName() {
        return this.name;
    }

    public String getGenre() {
        return this.genre;
    }

    public int getDebutYear() {
        return this.debutYear;
    }

    public boolean isActiveIn(int year) {
        if (debutYear != 0 && year >= this.debutYear)
            return true;
        else
            return false;
    }

    public String toString() {
        if(debutYear==0)
            return name + " (" + genre + ")";
        else
            return name + " (" + genre + ", since " + debutYear + ")";
    }

}
