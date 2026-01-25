package OOPS;

import java.util.Scanner;

public class StaticDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count = sc.nextInt();

        while (count-- > 0) {
            Counter obj = new Counter(); // Create Counter objects
        }

        System.out.println("Number of objects created : " + Counter.getCount());

        sc.close();
    }
}

class Counter {
    public static int count = 0;

    public Counter() {
        count++;
    }

    public static int getCount() {
        return count;
    }

    public static void resetCount() {
        count = 0;;
    }
}
