public class Main {
    public static void main(String[] args) {
        URLShortner shortener = new URLShortner();

        String longUrl = "https://www.example.com/some/very/long/path?query=123";

        String shortUrl = shortener.shorten(longUrl);
        System.out.println("Shortened: " + shortUrl);
        // Output: Shortened: https://tiny.ly/b

        String resolved = shortener.resolve(shortUrl);
        System.out.println("Resolved:  " + resolved);
        // Output: Resolved:  https://www.example.com/some/very/long/path?query=123

        // Same URL returns the same short link
        System.out.println("Same again: " + shortener.shorten(longUrl));
        // Output: Same again: https://tiny.ly/b
    }
}