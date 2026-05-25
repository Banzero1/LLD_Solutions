package MultiThreading.Qs1;

import java.io.File;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

public class DownloadManager {
    private ExecutorService executorService;
    BlockingQueue<FileDownloader> downloadQueue;
    public DownloadManager() {
        this.executorService = Executors.newFixedThreadPool(5);
        this.downloadQueue = new LinkedBlockingQueue<>();
    }

    public void addDownload(FileDownloader fileDownloader) {
        downloadQueue.add(fileDownloader);
       
    }

    public void startDownloads() {
        while (!downloadQueue.isEmpty()) {
            FileDownloader fileDownloader = downloadQueue.poll();
            if (fileDownloader != null) {
                executorService.submit(fileDownloader);
            }
        }
    }

    public void shutdown() {
        executorService.shutdown();
    }

}
