/*
SOLID
  S - Single Responsibility : one reason to change
  O - Open/Closed           : extend without editing old code
  L - Liskov Substitution   : a subclass must work where the parent works
  I - Interface Segregation : small, focused interfaces
  D - Dependency Inversion  : depend on abstractions  (shown below)

Android/Flutter use: repository pattern, easy to test with a fake.
*/
public class DependencyInversion {
    interface UserRepository {
        String findName();
    }

    static class FakeUserRepository implements UserRepository {
        @Override
        public String findName() {
            return "Test User";
        }
    }

    static class ProfileViewModel {
        private final UserRepository repository;

        ProfileViewModel(UserRepository repository) {  // injected
            this.repository = repository;
        }

        String title() {
            return "Hello, " + repository.findName();
        }
    }

    public static void main(String[] args) {
        System.out.println(new ProfileViewModel(new FakeUserRepository()).title());
    }
}

/*
Output:
Hello, Test User
*/
