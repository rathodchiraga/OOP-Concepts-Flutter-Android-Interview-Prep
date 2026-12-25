/*
static : belongs to the class, shared by all objects.
final  : variable cannot be reassigned, method cannot be overridden,
         class cannot be extended.

Note: a final reference can still point to an object whose contents change.
Android use: constants such as `static final String TAG`.
*/
import java.util.ArrayList;
import java.util.List;

public class StaticAndFinal {
    static class User {
        static int count = 0;
        final int id;

        User() {
            id = ++count;
        }
    }

    public static void main(String[] args) {
        User first = new User();
        User second = new User();
        System.out.println("IDs: " + first.id + ", " + second.id);
        System.out.println("Total users: " + User.count);

        final List<String> names = new ArrayList<>();
        names.add("Alice");          // allowed: object changes
        // names = new ArrayList<>(); // error: reference cannot change
        System.out.println(names);
    }
}

/*
Output:
IDs: 1, 2
Total users: 2
[Alice]
*/
