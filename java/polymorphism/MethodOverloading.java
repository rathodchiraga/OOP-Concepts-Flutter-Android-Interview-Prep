/*
Compile-time polymorphism (method overloading):
same method name, different parameter number, type or order.
The compiler chooses the method.

Changing only the return type is NOT overloading (compile error).
Android use: View has several constructors with different parameters.
*/
public class MethodOverloading {
    static class Calculator {
        int add(int a, int b) {
            return a + b;
        }

        int add(int a, int b, int c) {
            return a + b + c;
        }

        double add(double a, double b) {
            return a + b;
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add(5, 10));
        System.out.println(calc.add(5, 10, 15));
        System.out.println(calc.add(2.5, 3.5));
    }
}

/*
Output:
15
30
6.0
*/
