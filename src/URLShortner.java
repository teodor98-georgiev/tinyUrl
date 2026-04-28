import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class URLShortner {
    private static final String BASE62 =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String BASE_URL = "https://tiny.ly/";

    private final Map<String, String> shortToLong = new ConcurrentHashMap<>();
    private final Map<String, String> longToShort = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public String shorten(String longUrl) {
        if (longUrl == null || longUrl.isBlank()) {
            throw new IllegalArgumentException("URL must not be empty");
        }
        String existing = longToShort.get(longUrl);
        if (existing != null) {
            return toFullUrl(existing);
        }
        String code = encode(counter.getAndIncrement());
        shortToLong.put(code, longUrl);
        longToShort.put(longUrl, code);
        return toFullUrl(code);
    }

    public String resolve(String shortUrl) {
        String code = shortUrl.replace(BASE_URL, "");
        return shortToLong.getOrDefault(code, "URL not found");
    }

    private String toFullUrl(String code) {
        return BASE_URL + code;
    }

    private String encode(long num) {
        if (num == 0) return String.valueOf(BASE62.charAt(0));
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            sb.append(BASE62.charAt((int) (num % 62)));
            num /= 62;
        }
        return sb.reverse().toString();
    }
}
