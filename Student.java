
import java.util.Scanner;

class Student {
    String name;
    int rollNumber;
    int[] marks = new int[5];

    Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    void display() {
        System.out.println("\n===== STUDENT DETAILS =====");
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNumber);

        System.out.println("Marks in 5 Subjects:");

        for (int i = 0; i < 5; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNumber = sc.nextInt();

        int[] marks = new int[5];

        for (int i = 0; i < 5; i++) {
            while (true) {
                System.out.print("Enter marks for Subject " + (i + 1) + ": ");
                int mark = sc.nextInt();

                if (mark >= 0 && mark <= 100) {
                    marks[i] = mark;
                    break;
                } else {
                    System.out.println(
                        "Invalid marks! Enter marks between 0 and 100."
                    );
                }
            }
        }

        Student s1 = new Student(name, rollNumber, marks);
        s1.display();

        sc.close();
    }
}
