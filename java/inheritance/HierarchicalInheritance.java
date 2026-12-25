/*
Hierarchical inheritance: several classes extend the same superclass.
*/
public class HierarchicalInheritance {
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

    static class Cat extends Animal {
        void meow() {
            System.out.println("The cat meows.");
        }
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.bark();

        Cat cat = new Cat();
        cat.eat();
        cat.meow();
    }
}

/*
Output:
This animal eats food.
The dog barks.
This animal eats food.
The cat meows.
*/
