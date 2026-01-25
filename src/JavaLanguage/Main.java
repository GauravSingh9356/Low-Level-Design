package JavaLanguage;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Collection FrameWork
        List<Integer> data = new ArrayList<>();

        for (int i=0; i<10; i++) {
            data.add(i+1);
        }

        data.stream().forEach(System.out::println);
        data.forEach(System.out::println);

        data.remove(0);

        if (data.contains(10)) {
            System.out.println("Found the value");
        } else {
            System.out.println("Not found");
        }
    }
}
