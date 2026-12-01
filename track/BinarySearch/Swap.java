package track.BinarySearch;

import java.util.ArrayList;
import java.util.Collections;

public class Swap {
    public static void main(String[] args) {
        ArrayList al = new ArrayList<>();

        al.add(10); // 0
        al.add(20); // 1
        al.add(30); // 2
        al.add(40); // 3
        al.add(50); // 4

        System.out.println("Before Swap");
        System.out.println(al);
        Collections.swap(al, 0, 3);
        System.out.println("After Swap");
        System.out.println(al);
    }
}
