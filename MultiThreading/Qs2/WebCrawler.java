package MultiThreading.Qs2;

import java.util.List;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;

public class WebCrawler {
    ExecutorService executorService;
    BlockingDeque<CrawlTask> urlQueue;
    ConcurrentHashMap<String, Boolean> visitedUrls;
    private int maxpages=20;
    private int count=0;
    public WebCrawler() {
        this.executorService = Executors.newFixedThreadPool(5);
        this.urlQueue = new LinkedBlockingDeque<>();
        this.visitedUrls = new ConcurrentHashMap<>();
    }

    public void addUrl(CrawlTask url) {
        urlQueue.add(url);
    }

    public void startUrl() throws Exception{

        while(!urlQueue.isEmpty()&&count<maxpages)
        {
            count++;
            CrawlTask newurl=urlQueue.poll();
          //  Future<List<String>>ans=executorService.submit(newurl);
            CompletableFuture<List<String>> future = CompletableFuture.supplyAsync(() -> {
                try {
                    return newurl.call();
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }, executorService);
            List<String> anslist=future.get();
            for(String str:anslist)
            {
                if(visitedUrls.putIfAbsent(str, true)==null)
                {
                    //visitedUrls.put(str,true);
                    urlQueue.add(new CrawlTask(str));
                }
            }
        }
    }

    public void shutdown() {
        executorService.shutdown();
    }
}
