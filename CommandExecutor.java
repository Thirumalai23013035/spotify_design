public class CommandExecutor {

    private final MusicService service;

    public CommandExecutor(MusicService service) {
        this.service = service;
    }

    public void execute(Command command, String input) {

        switch (command) {

            case TRENDING:
                service.getTrendingSongs();
                break;

            case SEARCH_ARTIST:
                if (input.split(" ").length < 2) {
                    System.out.println("Usage: search <artist>");
                    break;
                }
                String artist = input.split(" ", 2)[1];
                service.searchArtist(artist);
                break;

            case FILTER_GENRE:
                if (input.split(" ").length < 2) {
                    System.out.println("Usage: genre <type>");
                    break;
                }
                String genre = input.split(" ", 2)[1];
                service.filterByGenre(genre);
                break;

            case ADD_ARTIST:
                {
                    String payload = input.trim();
                    String prefix = "add artist ";
                    if (!payload.toLowerCase().startsWith(prefix)) {
                        System.out.println("Usage: add artist <name>");
                        break;
                    }

                    String artistName = payload.substring(prefix.length()).trim();
                    if (artistName.isEmpty()) {
                        System.out.println("Artist name required");
                        break;
                    }

                    service.addArtist(artistName);
                }
                break;

            case ADD_SONG:
                {
                    String[] parts = input.split(" ", 6);
                    if (parts.length < 6) {
                        System.out.println("Usage: add song <id> <title> <artist> <genre>");
                        break;
                    }
                    String id = parts[2];
                    String title = parts[3];
                    String artist1 = parts[4];
                    String songGenre = parts[5];
                    service.addSong(id, title, artist1, songGenre);
                }
                break;

            case LIST_ARTISTS:
            case LIST_ARTIST:
                service.fetchArtists();
                break;

            case LIST_SONGS:
            case LIST_SONG:
                service.fetchSongs();
                break;

            case HELP:
                System.out.println("Commands:");
                System.out.println(" trending");
                System.out.println(" search <artist>");
                System.out.println(" genre <type>");
                System.out.println(" add artist <name>");
                System.out.println(" add song <id> <title> <artist> <genre>");
                System.out.println(" list artists");
                System.out.println(" list songs");
                System.out.println(" exit");
                break;

            case EXIT:
                System.out.println("Exiting...");
                System.exit(0);

            default:
                System.out.println("Invalid command");
        }
    }
}
