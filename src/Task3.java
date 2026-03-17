import java.util.LinkedHashMap;
import java.util.function.Supplier;

class StringUtils {
    public static boolean isPalindrome(String s) {
        // check if the string is the same backwards
        String reversed = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);
        }
        return reversed.equals(s);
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

class Task3 {
    private static class Test {
        public static boolean isPalindrome1() {
            return StringUtils.isPalindrome("i");
        }

        public static boolean isPalindrome2() {
            return StringUtils.isPalindrome("anna");
        }

        public static boolean isPalindrome3() {
            return StringUtils.isPalindrome("step on no pets");
        }

        public static boolean isPalindrome4() {
            return !StringUtils.isPalindrome("abca");
        }

    }

    public static void main(String[] args) {
        LinkedHashMap<String, Supplier<Boolean>> tests = new LinkedHashMap<>();
        tests.put("isPalindrome1", Test::isPalindrome1);
        tests.put("isPalindrome2", Test::isPalindrome2);
        tests.put("isPalindrome3", Test::isPalindrome3);
        tests.put("isPalindrome4", Test::isPalindrome4);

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
