import java.util.List;

public interface MusicService {

    void getTrendingSongs();

    void searchArtist(String name);

    void filterByGenre(String genre);

    void addArtist(String name);

    void addSong(String id, String title, String artist, String genre);

    void fetchArtists();

    void fetchSongs();
}
