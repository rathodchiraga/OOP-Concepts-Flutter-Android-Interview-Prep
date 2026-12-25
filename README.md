# OOP Concepts: Flutter / Android Interview Prep

Object-Oriented Programming with small, runnable examples in Java and Dart.

## Structure

    java
    ├── basics          ClassAndObject, StaticAndFinal
    ├── encapsulation   Encapsulation
    ├── abstraction     AbstractClassDemo, InterfaceDemo
    ├── inheritance     Single, Multilevel, Hierarchical, Multiple
    ├── polymorphism    MethodOverloading, MethodOverriding
    └── design          Composition, Singleton, DependencyInversion
    dart
    ├── oop_basics.dart
    └── dart_special.dart

## How to run

Java 11 or newer, one file at a time:

    java java/encapsulation/Encapsulation.java

Dart 3 or newer:

    dart run dart/oop_basics.dart

## The four pillars

| Pillar | Meaning | Android / Flutter example |
|---|---|---|
| Encapsulation | Hide data, control access | Private state in a ViewModel |
| Abstraction | Expose what, hide how | Repository interface |
| Inheritance | Reuse through "is-a" | `extends StatelessWidget` |
| Polymorphism | One call, many behaviours | Overriding `build()` |

## Quick interview answers

**Abstract class vs interface?** An abstract class can hold state and constructors, and you extend only one. An interface is a contract, and you can implement many.

**Overloading vs overriding?** Overloading: same name, different parameters, resolved at compile time. Overriding: same signature in a subclass, resolved at run time.

**Can we override a static or private method?** No. A static method is hidden, and a private method is not inherited.

**Why no multiple class inheritance in Java?** To avoid ambiguity (the diamond problem).

**Composition vs inheritance?** "has-a" vs "is-a". Composition gives looser coupling.

**`==` vs `equals()` in Java?** For objects, `==` compares references. `equals()` compares content if the class overrides it; override `hashCode()` with it.

## Java vs Dart

| Topic | Java | Dart |
|---|---|---|
| Method overloading | Yes | No (optional / named parameters) |
| Privacy | `private` | `_name`, private to the library |
| Interface | `interface` keyword | Every class is an implicit interface |
| Code sharing across classes | `default` methods | `mixin` with `with` |
