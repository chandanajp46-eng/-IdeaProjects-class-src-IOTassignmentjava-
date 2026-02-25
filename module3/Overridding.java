package IOTassignmentjava.module3;

public class Overridding {
        void show() {
            System.out.println("Parent method");
        }
    }

    class Child extends Overridding {
        void show() {
            System.out.println("Child method");
        }

        public static void main(String[] args) {
            Overridding obj = new Child();
            obj.show();
        }
    }

