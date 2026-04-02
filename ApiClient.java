public interface ApiClient {

    String fetchTrending();

    String fetchArtist(String name);

    String fetchByGenre(String genre);
}
