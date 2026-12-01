package track.Collections.Queue;

import java.util.*;

public class ArrayListPgm3 {
    public static void main(String[] args) {

        ArrayList al = new ArrayList();

        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);

        System.out.println("Before sorting....");
        System.out.println(al);

        Collections.sort(al);

        System.out.println("After sorting....");
        System.out.println(al);

        System.out.println("Maximum value: " + Collections.max(al));
        System.out.println("Minimum value: " + Collections.min(al));

        ArrayList al2 = new ArrayList();

        al2.add("Hi");
        al2.add("Bye");
        al2.add("Hey");
        al2.add("Sunil");
        al2.add("Kiran");

        System.out.println("Before sorting...");
        System.out.println(al2);

        Collections.sort(al2);

        System.out.println("After sorting...");
        System.out.println(al2);
    }
}
