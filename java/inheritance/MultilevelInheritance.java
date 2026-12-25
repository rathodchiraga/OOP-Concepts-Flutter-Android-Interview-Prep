/*
Multilevel inheritance: a chain, Puppy -> Dog -> Animal.
*/
public class MultilevelInheritance {
    static class Animal {
        void eat() {
            System.out.println("This animal eats food.");
        }
    }

    static class Dog extends Animal {
        void bark() {
            System.out.println("The dog barks.");
        }
    }

    static class Puppy extends Dog {
        void sleep() {
            System.out.println("The puppy sleeps.");
        }
    }

    public static void main(String[] args) {
        Puppy puppy = new Puppy();
        puppy.eat();
        puppy.bark();
        puppy.sleep();
    }
}

/*
Output:
This animal eats food.
The dog barks.
The puppy sleeps.
*/
