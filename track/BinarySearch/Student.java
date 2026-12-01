package track.BinarySearch;

public class Student implements Comparable<Student> {
    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student obj) {
        if (this.roll > obj.roll) {
            return 1;
        } else if (this.roll < obj.roll) {
            return -1;
        } else {
            return 0;
        }
    }

    // @Override

    // public int compareTo(Student obj)
    // {
    // return this.roll > obj.roll;
    // }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }

}
