
package Heaps;

import java.util.Arrays;

public class CustomComparator {

    static class Student implements Comparable<Student> {
        String name;
        int rno;
        double cgpa;

        Student(String name, int rno, double cgpa) {
            this.name = name;
            this.rno = rno;
            this.cgpa = cgpa;
        }

        public int compareTo(Student s) {
            return this.rno - s.rno;
        }
    }

    public static void main(String[] args) {

        Student s1 = new Student("rohit", 234, 8.8);
        Student s2 = new Student("roh", 230, 8.58);
        Student s3 = new Student("ro", 233, 8.85);
        Student s4 = new Student("hit", 235, 8.38);

        Student[] arr = {s1, s2, s3, s4};

        Arrays.sort(arr);

        for (Student s : arr) {
            System.out.println(
                s.name + " " + s.rno + " " + s.cgpa
            );
        }
    }
}
