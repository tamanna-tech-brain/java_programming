package OOPS;

import java.util.Scanner;

public class UserDefinedDataTypes {
    public static class Student{
        String name;
        int rno;
        double cgpa;
        void print(){
            System.out.println(name+ " "+rno+ " "+cgpa);

        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student();
        s1.name = "Tannu";
        s1.rno = 205;
        s1.cgpa = 7.69;

        Student s2 = new Student();
        s2.name = "Surbhi";
        s2.rno = 204;
        s2.cgpa = 9.8;

        Student s3 = new Student();
        s3.name = "Taksh";
        s3.rno = 206;
        s3.cgpa = 9.5;

        Student s4 = new Student();
        s4.name = "shruti";
        s4.rno = 207;
        s4.cgpa = sc.nextDouble();

        // System.out.println(s1.name+ " "+ s1.rno+ " "+s1.cgpa);
        // System.out.println(s2.name+ " "+ s2.rno+ " "+s2.cgpa);
        // System.out.println(s3.name+ " "+ s3.rno+ " "+s3.cgpa);
        // System.out.println(s4.name+ " "+ s4.rno+ " "+s4.cgpa);
        s1.cgpa = 9.8;
        // System.out.println(s1.name+ " "+ s1.rno+ " "+s1.cgpa);
        s1.print();
        s2.print();
        s3.print();
        s4.print();

    }
}
