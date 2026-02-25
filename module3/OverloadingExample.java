package IOTassignmentjava.module3;

public class OverloadingExample {
        int add(int a, int b) {
            return a + b;
        }

        int add(int a, int b, int c) {
            return a + b + c;
        }

        public static void main(String[] args) {
            OverloadingExample obj = new OverloadingExample();

            System.out.println(obj.add(5, 10));
            System.out.println(obj.add(5, 10, 15));
        }
    }

