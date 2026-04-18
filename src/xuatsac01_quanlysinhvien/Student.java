package xuatsac01_quanlysinhvien;

import java.util.Scanner;

public class Student {
    public int id;
    public String name;
    public double gpa;

    public static int countStudent = 0;

    final double SCORE_FACTOR = 0.25;

    public Student()
    {
        countStudent++;
    }

    public Student(int id, String name, double gpa)
    {
        this();
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public void input()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập ID: ");
        this.id = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập tên: ");
        this.name = sc.nextLine();
        System.out.print("Nhập gpa: ");
        this.gpa = sc.nextDouble();
    }

    public void print()
    {
        System.out.println("Student ID: " + id + " Name: " + name + " GPA: " + gpa);
    }

    public double getGpa()
    {
        return this.gpa;
    }

    public static int getTotalStudent()
    {
        return countStudent;
    }
}
