/*
Encapsulation: keep data private and give controlled access through methods,
so an object can never be put into an invalid state.

Access modifiers
  private   : same class only
  (default) : same package
  protected : same package + subclasses
  public    : everywhere

Android use: ViewModel keeps MutableLiveData private and exposes LiveData.
*/
public class Encapsulation {
    static class Person {
        private String name;
        private int age;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            if (name == null || name.trim().isEmpty()) {
                System.out.println("Name cannot be empty.");
                return;
            }
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            if (age <= 0) {
                System.out.println("Age cannot be negative or zero.");
                return;
            }
            this.age = age;
        }
    }

    public static void main(String[] args) {
        Person person = new Person();
        person.setName("Alice");
        person.setAge(25);
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());

        person.setAge(-5);   // rejected
        System.out.println("Age is still: " + person.getAge());
    }
}

/*
Output:
Name: Alice
Age: 25
Age cannot be negative or zero.
Age is still: 25
*/
