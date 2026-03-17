import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.function.Supplier;

class User {
    private static int nextId = 0;
    public final int id;
    public final String name;

    public User(String name) {
        // write a constructor that assigns every user a different unique id
    }
}

/*
 *
 *
 *
 * tests
 *
 *
 *
 */

class Task2 {
    private static class Test {
        public static boolean validConstructor1() {
            User u = new User("Jasmin");
            return u.name.equals("Jasmin");
        }

        public static boolean uniqueIds1() {
            HashSet<Integer> ids = new HashSet<>();
            ids.add(new User("Arjan").id);
            ids.add(new User("Ben").id);
            ids.add(new User("Carmen").id);
            ids.add(new User("Daimon").id);
            return ids.size() == 4;
        }
    }

    public static void main(String[] args) {
        LinkedHashMap<String, Supplier<Boolean>> tests = new LinkedHashMap<>();
        tests.put("validConstructor1", Test::validConstructor1);
        tests.put("uniqueIds1", Test::uniqueIds1);

        for (String testName : tests.keySet()) {
            Supplier<Boolean> test = tests.get(testName);
            boolean passed = false;

            try {
                passed = test.get();
            } catch (Exception e) {
                e.printStackTrace(System.err);
            }

            if (passed) {
                System.out.println("✅ " + testName + "\n");
            } else {
                System.err.println("❌ " + testName + "\n");
            }
        }
    }
}
