package Structural.Bridge;

public class SDQuality implements VideoQuality{
    @Override
    public void load(String title) {
        System.out.println("Streaming " + title + " in SD Quality");
    }
}
