package LuyenTap3;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(1,"Nguyen Van A",18,3.6);
        Student s2 = new Student(2,"Nguyen Van B",20,2.58);
        Student s3 = new Student(3,"Nguyen Van C",19,4.5);
        s1.printInfo();
        s2.printInfo();
        s3.printInfo();
        System.out.println("Tổng số sinh viên được tạo: " + Student.getCount());;

    }
}
