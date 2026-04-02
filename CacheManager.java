import java.util.HashMap;
import java.util.Map;

public class CacheManager {

    private Map<String, String> cache = new HashMap<>();

    public void saveData(String key, String data) {
        cache.put(key, data);
    }

    public String loadData(String key) {
        return cache.get(key);
    }

    public boolean isCached(String key) {
        return cache.containsKey(key);
    }
}
