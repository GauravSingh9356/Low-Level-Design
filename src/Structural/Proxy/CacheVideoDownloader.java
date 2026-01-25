package Structural.Proxy;

import java.util.HashMap;
import java.util.Map;

public class CacheVideoDownloader implements VideoDownloader {
    RealVideoDownloader realVideoDownloader;
    private Map<String, String> cache;

    public CacheVideoDownloader() {
        this.realVideoDownloader = new RealVideoDownloader();
        this.cache = new HashMap<>();
    }
    @Override
    public String downloadVideo(String url) {
        if (cache.containsKey(url)) {
            return cache.get(url);
        }
        String video = realVideoDownloader.downloadVideo(url);
        cache.put(url, video);
        return video;
    }
}
