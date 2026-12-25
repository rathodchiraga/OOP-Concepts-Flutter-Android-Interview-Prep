/*
Runtime polymorphism (method overriding):
a subclass redefines a parent method with the same signature.
The object's actual type decides which method runs.

static, private and final methods are not overridden.
A static method with the same signature only HIDES the parent's.

Android use: onCreate(). Flutter use: build().
*/
public class MethodOverriding {
    static class Animal {
        void sound() {
            System.out.println("Animal makes a sound");
        }

        static void type() {
            System.out.println("static Animal");
        }
    }

    static class Dog extends Animal {
        @Override
        void sound() {
            System.out.println("Dog barks");
        }

        static void type() {    // hiding, not overriding
            System.out.println("static Dog");
        }
    }

    static class Cat extends Animal {
        @Override
        void sound() {
            System.out.println("Cat meows");
        }
    }

    public static void main(String[] args) {
        Animal[] animals = {new Animal(), new Dog(), new Cat()};
        for (Animal animal : animals) {
            animal.sound();
        }

        Animal dog = new Dog();
        dog.type();   // chosen by reference type (prefer Animal.type())
    }
}

/*
Output:
Animal makes a sound
Dog barks
Cat meows
static Animal
*/
