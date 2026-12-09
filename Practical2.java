class Student {
    int roll;
    String name;
    static int count = 0;

    Student(int roll, String name) {
        this.roll = roll;
        this.name = name;
        count++;
    }

    void show() {
        System.out.println(roll + " " + name);
    }

    static void total() {
        System.out.println("Total students: " + count);
    }
}

public class Practical2 {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Aleena");
        Student s2 = new Student(102, "Lily");

        s1.show();
        s2.show();

        Student.total();
    }
}
