/*
Abstract class: cannot be instantiated; a base for related subclasses.
  - Can have abstract and concrete methods
  - Can have constructors and instance fields
  - A class can extend only ONE abstract class

Android use: RecyclerView.Adapter. Flutter use: StatelessWidget.
*/
public class AbstractClassDemo {
    static abstract class Animal {
        protected final String name;

        Animal(String name) {
            this.name = name;
        }

        abstract void sound();          // subclass must implement

        void eat() {                    // shared behaviour
            System.out.println(name + " eats food.");
        }
    }

    static class Dog extends Animal {
        Dog() {
            super("Dog");
        }

        @Override
        void sound() {
            System.out.println("The dog barks.");
        }
    }

    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.sound();
        animal.eat();
    }
}

/*
Output:
The dog barks.
Dog eats food.
*/
