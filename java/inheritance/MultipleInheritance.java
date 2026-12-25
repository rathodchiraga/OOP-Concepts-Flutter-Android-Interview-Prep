/*
Java has no multiple inheritance of classes (to avoid the diamond problem),
but a class can implement several interfaces.

Interview point: if two interfaces have the same default method,
the class MUST override it. Use InterfaceName.super.method() to pick one.
*/
public class MultipleInheritance {
    interface Animal {
        void eat();

        default void info() {
            System.out.println("I am an animal.");
        }
    }

    interface Pet {
        void play();

        default void info() {
            System.out.println("I am a pet.");
        }
    }

    static class Dog implements Animal, Pet {
        @Override
        public void eat() {
            System.out.println("The dog eats food.");
        }

        @Override
        public void play() {
            System.out.println("The dog plays with a ball.");
        }

        @Override
        public void info() {       // resolves the conflict
            Animal.super.info();
            Pet.super.info();
        }
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.play();
        dog.info();
    }
}

/*
Output:
The dog eats food.
The dog plays with a ball.
I am an animal.
I am a pet.
*/
