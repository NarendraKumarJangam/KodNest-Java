package track.Collections.Queue;

import java.util.ArrayDeque;

public class ArrayDequeDemo {
    public static void main(String[] args) {
        ArrayDeque ad = new ArrayDeque();

        ad.add(10);
        ad.add(20);
        ad.add(30);
        System.out.println(ad);
        ad.add(77);
        ad.add(88);
        ad.addFirst(99);
        System.out.println(ad);
        System.out.println(ad.remove());
    }
}
