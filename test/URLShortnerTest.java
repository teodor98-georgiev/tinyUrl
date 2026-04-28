import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class URLShortnerTest {

    private static final String BASE_URL = "https://tiny.ly/";
    private URLShortner shortner;

    @BeforeEach
    void setUp() {
        shortner = new URLShortner();
    }

    @Test
    void shorten_returnsShortUrlWithBasePrefix() {
        String result = shortner.shorten("https://example.com");
        assertTrue(result.startsWith(BASE_URL));
    }

    @Test
    void shorten_sameLongUrlReturnsSameShortUrl() {
        String first = shortner.shorten("https://example.com");
        String second = shortner.shorten("https://example.com");
        assertEquals(first, second);
    }

    @Test
    void shorten_differentLongUrlsReturnDifferentShortUrls() {
        String first = shortner.shorten("https://example.com");
        String second = shortner.shorten("https://other.com");
        assertNotEquals(first, second);
    }

    @Test
    void shorten_shortUrlCodeIsNotEmpty() {
        String result = shortner.shorten("https://example.com");
        String code = result.replace(BASE_URL, "");
        assertFalse(code.isBlank());
    }

    @Test
    void shorten_resolveRoundTrip() {
        String longUrl = "https://example.com/some/path?query=1";
        String shortUrl = shortner.shorten(longUrl);
        assertEquals(longUrl, shortner.resolve(shortUrl));
    }

    @Test
    void shorten_multipleUrlsAllResolveCorrectly() {
        String url1 = "https://alpha.com";
        String url2 = "https://beta.com";
        String url3 = "https://gamma.com";

        String short1 = shortner.shorten(url1);
        String short2 = shortner.shorten(url2);
        String short3 = shortner.shorten(url3);

        assertEquals(url1, shortner.resolve(short1));
        assertEquals(url2, shortner.resolve(short2));
        assertEquals(url3, shortner.resolve(short3));
    }
}
