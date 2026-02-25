package IOTassignmentjava.module2;

public class Student{
        String name;
        int age;
        Student() {
            name = "Unknown";
            age = 0;
        }
        Student(String n, int a) {
            name = n;
            age = a;
        }

        void display() {
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
        }

        public static void main(String[] args) {

            Student s1 = new Student();
            Student s2 = new Student("ABC", 43);

            System.out.println("Student 1:");
            s1.display();

            System.out.println("\nStudent 2:");
            s2.display();
        }
    }


