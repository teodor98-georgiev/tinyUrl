import java.util.HashMap;
import java.util.Map;

public class URLShortner {
    private static final String BASE62 =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String BASE_URL = "https://tiny.ly/";

    private final Map<String, String> shortToLong = new HashMap<>();
    private final Map<String, String> longToShort = new HashMap<>();
    private int counter = 1;

    // Shorten a long URL
    public String shorten(String longUrl) {
        if (longToShort.containsKey(longUrl)) {
            return BASE_URL + longToShort.get(longUrl);
        }
        String code = encode(counter++);
        shortToLong.put(code, longUrl);
        longToShort.put(longUrl, code);
        return BASE_URL + code;
    }

    // Resolve a short URL back to the original
    public String resolve(String shortUrl) {
        String code = shortUrl.replace(BASE_URL, "");
        return shortToLong.getOrDefault(code, "URL not found");
    }

    // Base62 encoding of a number
    private String encode(int num) {
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            sb.append(BASE62.charAt(num % 62));
            num /= 62;
        }
        return sb.reverse().toString();
    }
}
