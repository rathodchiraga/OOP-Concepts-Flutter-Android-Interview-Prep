/*
Interface: a contract that unrelated classes can follow.
  - Abstract methods are implicitly public
  - default and static methods (Java 8), private methods (Java 9)
  - Fields are only constants (public static final)
  - No constructors
  - A class can implement MANY interfaces

Android use: View.OnClickListener. A one-method interface can be a lambda.
*/
public class InterfaceDemo {
    interface OnClickListener {         // functional interface
        void onClick(String id);
    }

    interface Animal {
        void sound();

        default void eat() {
            System.out.println("This animal eats food.");
        }

        static String kingdom() {
            return "Animalia";
        }
    }

    static class Dog implements Animal {
        @Override
        public void sound() {
            System.out.println("The dog barks.");
        }
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sound();
        dog.eat();
        System.out.println(Animal.kingdom());

        OnClickListener listener = id -> System.out.println("Clicked " + id);
        listener.onClick("btnSave");
    }
}

/*
Output:
The dog barks.
This animal eats food.
Animalia
Clicked btnSave
*/
