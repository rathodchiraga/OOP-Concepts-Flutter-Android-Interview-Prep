/*
Inheritance is "is-a". Composition is "has-a".
Prefer composition when you only want to reuse behaviour.

Aggregation : the part can live without the whole (Team has Players).
Composition : the whole owns the part (Car creates its Engine).

Flutter use: widgets are built by composing smaller widgets.
*/
public class Composition {
    static class Engine {
        void start() {
            System.out.println("Engine started");
        }
    }

    static class Car {
        private final Engine engine = new Engine();

        void drive() {
            engine.start();
            System.out.println("Car is moving");
        }
    }

    public static void main(String[] args) {
        new Car().drive();
    }
}

/*
Output:
Engine started
Car is moving
*/
