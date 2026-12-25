// Dart privacy is per library (file), using a leading underscore.
// Dart has no method overloading: use optional or named parameters.

class Person {
  Person(this.name, [this._age = 1]);

  final String name;
  int _age;

  int get age => _age;

  set age(int value) {
    if (value > 0) _age = value;
  }
}

class Calculator {
  int add(int a, int b, [int c = 0]) => a + b + c;
}

abstract class Animal {
  void sound();
  void eat() => print('This animal eats food.');
}

class Dog extends Animal {
  @override
  void sound() => print('Dog barks');
}

void main() {
  final person = Person('Alice', 25)..age = -5;
  print('${person.name} ${person.age}');

  print(Calculator().add(5, 10));
  print(Calculator().add(5, 10, 15));

  final Animal animal = Dog();
  animal.sound();
  animal.eat();
}

/*
Output:
Alice 25
15
30
Dog barks
This animal eats food.
*/
