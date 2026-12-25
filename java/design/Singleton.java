/*
Singleton: only one instance of a class.
This "holder" form is lazy and thread safe.

Android use: database or API client.
Never keep an Activity context in a singleton (memory leak).
*/
public class Singleton {
    static class ApiClient {
        private ApiClient() {
        }

        private static class Holder {
            static final ApiClient INSTANCE = new ApiClient();
        }

        static ApiClient getInstance() {
            return Holder.INSTANCE;
        }
    }

    public static void main(String[] args) {
        System.out.println(ApiClient.getInstance() == ApiClient.getInstance());
    }
}

/*
Output:
true
*/
