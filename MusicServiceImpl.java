import java.util.ArrayList;
import java.util.List;

public class MusicServiceImpl implements MusicService {

    private ApiClient api;
    private CacheManager cache;
    private final List<Artist> artists = new ArrayList<>();
    private final List<Song> songs = new ArrayList<>();

    public MusicServiceImpl(ApiClient api, CacheManager cache) {
        this.api = api;
        this.cache = cache;
    }

    @Override
    public void getTrendingSongs() {
        String key = "trending";

        if (cache.isCached(key)) {
            System.out.println("Loaded from cache");
            System.out.println(cache.loadData(key));
        } else {
            String data = api.fetchTrending();
            cache.saveData(key, data);
            System.out.println(data);
        }
    }

    @Override
    public void searchArtist(String name) {
        String data = api.fetchArtist(name);
        System.out.println(data);
    }

    @Override
    public void filterByGenre(String genre) {
        String data = api.fetchByGenre(genre);
        System.out.println(data);
    }

    @Override
    public void addArtist(String name) {
        artists.add(new Artist(name));
        System.out.println("Artist added: " + name);
    }

    @Override
    public void addSong(String id, String title, String artist, String genre) {
        songs.add(new Song(id, title, artist, genre));
        System.out.println("Song added: " + title + " by " + artist);
    }

    @Override
    public void fetchArtists() {
        if (artists.isEmpty()) {
            System.out.println("No artists stored.");
            return;
        }
        System.out.println("Stored artists:");
        for (Artist a : artists) {
            System.out.println(" - " + a.getDetails());
        }
    }

    @Override
    public void fetchSongs() {
        if (songs.isEmpty()) {
            System.out.println("No songs stored.");
            return;
        }
        System.out.println("Stored songs:");
        for (Song s : songs) {
            System.out.println(" - " + s);
        }
    }
}

