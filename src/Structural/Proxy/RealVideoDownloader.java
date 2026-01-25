package Structural.Proxy;

public class RealVideoDownloader implements VideoDownloader{

    @Override
    public String downloadVideo(String url) {
        System.out.println("Downlloading video from URL: " + url);
        return "Video content from " + url;
    }
}
