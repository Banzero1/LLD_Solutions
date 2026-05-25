package MultiThreading.Qs2;

public class Main {
    public static void main(String[] args) {
       // Urlfetcher urlfetcher = new Urlfetcher("http://example.com");
        WebCrawler webCrawler = new WebCrawler();
        webCrawler.addUrl(new CrawlTask("http://example.com"));
        try {

            webCrawler.startUrl();

        } catch (Exception e) {

            e.printStackTrace();
        }
      //  webCrawler.startUrl();
            webCrawler.shutdown();
    }
}
