package MultiThreading.Qs2;
import java.util.List;
import java.util.concurrent.Callable;

class CrawlTask implements Callable<List<String>>{
    private String url;
    Urlfetcher urlfetcher;
    public CrawlTask(String url)
    {
        this.url=url;
        this.urlfetcher=new Urlfetcher(url);
    }

    @Override
    public List<String> call() throws Exception{
        // Simulate crawling the URL and extracting links
        List<String> links = urlfetcher.fetchurl();
        System.out.println("Crawled URL: " + url );
        return links;
    }

}