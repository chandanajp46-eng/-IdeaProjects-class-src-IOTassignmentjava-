package IOTassignmentjava.module3;

public class inhertance {
        void eat() {
            System.out.println("Animal is eating");
        }
    }

    class Dog extends inhertance {
        void bark() {
            System.out.println("Dog is barking");
        }
    }

    class inhertancedemo {
        public static void main(String[] args) {

            Dog d = new Dog();

            d.eat();   // inherited method
            d.bark();  // own method
        }
    }

