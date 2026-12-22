public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        if(name==null || name.isBlank())
            this.name = "New playlist";
        else
            this.name = name;

        if(capacity<1)
            capacity = 1;
        else if(capacity>100)
            capacity = 100;

        this.songs = new Song[capacity];
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return songs.length;
    }

    public boolean add(Song s) {
        if(s==null || this.count==getCapacity()) {
            return false;
        }
        for(int i = 0; i<this.count; i++) {
            if(this.songs[i]==s)
                return false;
        }

        this.songs[count] = s;
        count++;
        return true;
    }

    public Song get(int index) {
        if(index<0 || index>=this.count)
            return null;
        else
            return this.songs[index];
    }

    public Song remove(int index) {
        if(index<0 || index>=this.count)
            return null;

        Song removed = songs[index];
        for (int i = index; i < count - 1; i++) {
            this.songs[i] = songs[i + 1];
        }

        count--;
        songs[count] = null;
        return removed;
    }

    public boolean moveUp(int index) {
        if(index<1 || index>=this.count)
            return false;

        Song temp = songs[index];
        songs[index] = songs[index-1];
        songs[index-1] = temp;
        return true;
    }


    public void playAll() {
        for(int i = 0; i<count; i++) {
            songs[i].play();
        }
    }

    public int totalSeconds() {
        int sum = 0;
        for(int i = 0; i<count; i++) {
            sum += songs[i].getSeconds();
        }
        return sum;
    }

    public Song mostPlayed() {
        int most = 0;
        for(int i = 1; i<count; i++) {
            if(songs[most].getPlays()<songs[i].getPlays())
                most = i;
        }
    return songs[most];
    }

    public Song[] getSongs() {
        Song[] copy = new Song[count];
        for(int i = 0; i<count; i++) {
            copy[i] = songs[i];
        }
    return copy;
    }

    public String toString() {
        int m = this.totalSeconds() / 60;
        int s = this.totalSeconds() % 60;

        return name + ": " + count + "/" + getCapacity() + " songs, " + String.format("%d:%02d", m, s);
    }

    public void printReport() {
        System.out.println(toString());
        for(int i = 0; i<count; i++) {
            System.out.println(i+1 + ". " + songs[i]);
        }
    }
}
