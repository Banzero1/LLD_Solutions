package MultiThreading.Qs1;

public class Main {
    public static void main(String[] args) {
        DownloadManager downloadManager = new DownloadManager();
        downloadManager.addDownload(new FileDownloader("http://example.com/file1.zip","file1.zip"));
            downloadManager.addDownload(new FileDownloader("http://example.com/file2.zip","file2.zip"));

        downloadManager.startDownloads();
        downloadManager.shutdown();
    }
}
