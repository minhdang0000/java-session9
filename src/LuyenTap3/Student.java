package LuyenTap3;

public class Student {
    private int id;
    private String fullName;
    private int age;
    private double gpa;
    public static int count = 0;
    public final double MIN_GPA = 0.0;
    public final double MAX_GPA = 4.0;


    public Student(int id, String fullName, int age, double gpa) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        if (gpa >= MIN_GPA && gpa <= MAX_GPA) {
            this.gpa = gpa;
        } else {
            this.gpa = MIN_GPA;
            System.out.println("Cảnh báo: GPA của " + fullName + " không hợp lệ! Đã đưa về " + MIN_GPA);
        }
        count++;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public void printInfo(){
        System.out.println("Student ID: " + id);
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println();
    }
    public static int getCount() {
        return count;
    }
}
