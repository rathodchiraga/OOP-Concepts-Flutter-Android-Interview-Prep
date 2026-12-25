// Frequently asked in Flutter interviews:
// mixin, implicit interface, factory constructor, sealed class.

mixin Swimmer {
  void swim() => print('Swimming');
}

// Every class is also an interface.
class Printer {
  void printData() => print('Printing');
}

class MockPrinter implements Printer {
  @override
  void printData() => print('Mock printing');
}

class Duck with Swimmer {}

class Logger {
  Logger._();
  static final Logger _instance = Logger._();
  factory Logger() => _instance;
}

sealed class UiState {}

class Loading extends UiState {}

class Success extends UiState {
  Success(this.data);
  final String data;
}

String render(UiState state) => switch (state) {
      Loading() => 'Loading...',
      Success(:final data) => data,
    };

void main() {
  Duck().swim();
  MockPrinter().printData();
  print(identical(Logger(), Logger()));
  print(render(Loading()));
  print(render(Success('Done')));
}

/*
Output:
Swimming
Mock printing
true
Loading...
Done
*/
