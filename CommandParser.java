public class CommandParser {

    public Command parseCommand(String input) {

        if (input == null) return Command.UNKNOWN;
        input = input.trim().toLowerCase();

        if (input.startsWith("trending")) return Command.TRENDING;
        if (input.startsWith("search")) return Command.SEARCH_ARTIST;
        if (input.startsWith("genre")) return Command.FILTER_GENRE;
        if (input.startsWith("add artist")) return Command.ADD_ARTIST;
        if (input.startsWith("add song")) return Command.ADD_SONG;
        if (input.startsWith("list artists")) return Command.LIST_ARTISTS;
        if (input.startsWith("list songs")) return Command.LIST_SONGS;
        if (input.startsWith("list artist")) return Command.LIST_ARTIST;
        if (input.startsWith("list song")) return Command.LIST_SONG;
        if (input.startsWith("help")) return Command.HELP;
        if (input.startsWith("exit")) return Command.EXIT;

        return Command.UNKNOWN;
    }
}
