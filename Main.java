import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CommandParser parser = new CommandParser();

        ApiClient apiClient = new SpotifyApiClient();
        CacheManager cacheManager = new CacheManager();
        MusicService service = new MusicServiceImpl(apiClient, cacheManager);
        CommandExecutor executor = new CommandExecutor(service);

        while (true) {
            System.out.println("type help to show commands");
            System.out.print("music-cli > ");
            String input = sc.nextLine();

            Command command = parser.parseCommand(input);
            executor.execute(command, input);
        }
    }
}
