package kha01_khoitaodoituongsinhvien;

public class Student {
    public int id;
    public String name;
    public int age;

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public void info() {
        System.out.print("ID: " + this.id + ", Name: " + this.name + ", Age: " + this.age);
    }
}
