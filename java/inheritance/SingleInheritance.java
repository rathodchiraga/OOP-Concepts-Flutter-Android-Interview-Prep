/*
Single inheritance: one class extends one superclass.
`super` refers to the parent. The parent constructor runs first.

Android use: MainActivity extends AppCompatActivity.
*/
public class SingleInheritance {
    static class Animal {
        Animal() {
            System.out.println("Animal constructor");
        }

        void eat() {
            System.out.println("This animal eats food.");
        }
    }

    static class Dog extends Animal {
        Dog() {
            super();   // added automatically if omitted
            System.out.println("Dog constructor");
        }

        void bark() {
            System.out.println("The dog barks.");
        }
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.bark();
    }
}

/*
Output:
Animal constructor
Dog constructor
This animal eats food.
The dog barks.
*/
