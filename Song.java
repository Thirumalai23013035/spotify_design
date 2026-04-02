public class Song {

    private String id;
    private String title;
    private String artist;
    private String genre;

    public Song(String id, String title, String artist, String genre) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.genre = genre;
    }

    @Override
    public String toString() {
        return title + " - " + artist;
    }
}
