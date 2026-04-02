public class SpotifyApiClient implements ApiClient {

    @Override
    public String fetchTrending() {
        return "Trending Songs:\n1. Song A - Artist X\n2. Song B - Artist Y";
    }

    @Override
    public String fetchArtist(String name) {
        return "Songs by " + name + ":\n- Song 1\n- Song 2";
    }

    @Override
    public String fetchByGenre(String genre) {
        return "Genre: " + genre + "\n- Song G1\n- Song G2";
    }
}
