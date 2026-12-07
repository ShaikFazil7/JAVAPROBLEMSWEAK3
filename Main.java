
class Student {
    int studentId;
    String name;
    String department;
    int mark1, mark2, mark3;

    Student(int studentId, String name, String department,
            int mark1, int mark2, int mark3) {

        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    double calculatePercentage() {
        return calculateTotal() / 3.0;
    }

    void checkResult() {
        if (mark1 >= 35 && mark2 >= 35 && mark3 >= 35) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }

    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Mark 1: " + mark1);
        System.out.println("Mark 2: " + mark2);
        System.out.println("Mark 3: " + mark3);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.println("Percentage: " + calculatePercentage() + "%");
        checkResult();
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun", "CSE", 80, 75, 90);

        Student s2 = new Student(102, "Priya", "ECE", 60, 30, 70);

        Student s3 = new Student(103, "Kiran", "IT", 85, 90, 95);

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}
