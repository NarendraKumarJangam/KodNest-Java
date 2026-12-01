package track.BinarySearch;

import java.util.*;

public class StudentApp {
    public static void main(String[] args) {
        Student s1 = new Student(11, "Amith", 80.5);
        Student s2 = new Student(5, "Kumar", 65.5);
        Student s3 = new Student(44, "Ram", 90.9);

        ArrayList al = new ArrayList();
        al.add(s1);
        al.add(s2);
        al.add(s3);
        System.out.println(al);
        Collections.sort(al);
        System.out.println(al);
    }
}
