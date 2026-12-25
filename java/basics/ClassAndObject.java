/*
Class  : a blueprint.
Object : an instance of that blueprint, created with `new`.
Constructor : runs when the object is created. `this` means the current object.

Flutter/Android use: every Widget, Activity and model is a class.
*/
public class ClassAndObject {
    static class Car {
        private final String brand;
        private final int year;

        Car(String brand, int year) {   // parameterized constructor
            this.brand = brand;
            this.year = year;
        }

        Car(String brand) {             // constructor overloading
            this(brand, 2026);          // calls the constructor above
        }

        String info() {
            return brand + " " + year;
        }
    }

    public static void main(String[] args) {
        System.out.println(new Car("Tata", 2024).info());
        System.out.println(new Car("Honda").info());
    }
}

/*
Output:
Tata 2024
Honda 2026
*/
