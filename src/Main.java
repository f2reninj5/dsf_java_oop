import java.util.LinkedHashMap;
import java.util.function.Supplier;

class Time {
    public int hour;
    public int minute;
    public int second;

    public Time(int hour, int minute, int second) throws IllegalArgumentException {
        // throw an exception if an argument is invalid
        if (hour < 0 || hour > 23) {
            throw new IllegalArgumentException("Hour must be between 0 and 23");
        }
        if (minute < 0 || minute > 59) {
            throw new IllegalArgumentException("Minute must be between 0 and 59");
        }
        if (second < 0 || second > 59) {
            throw new IllegalArgumentException("Second must be between 0 and 59");
        }

        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public static Time fromSeconds(int seconds) throws IllegalArgumentException {
        // return a Time object created from the number of seconds
        int hour = seconds / (60 * 60);
        int minute = (seconds % (60 * 60)) / 60;
        int second = seconds % 60;
        return new Time(hour, minute, second);
    }

    public String toString() {
        // return a String representation of the time
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }

    public int toSeconds() {
        // return the number of seconds since midnight
        return hour * 60 * 60 + minute * 60 + second;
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
* */

class Test {
    public static boolean validConstructor1() {
        Time t = new Time(0, 0, 0);
        return t.hour == 0 && t.minute == 0 && t.second == 0;
    }

    public static boolean validConstructor2() {
        Time t = new Time(13, 52, 24);
        return t.hour == 13 && t.minute == 52 && t.second == 24;
    }

    public static boolean invalidConstructor1() {
        try {
            Time t = new Time(25, 0, 0);
        }
        catch (IllegalArgumentException e) {
            return true;
        }
        return false;
    }

    public static boolean invalidConstructor2() {
        try {
            Time t = new Time(-1, 0, 0);
        }
        catch (IllegalArgumentException e) {
            return true;
        }
        return false;
    }

    public static boolean invalidConstructor3() {
        try {
            Time t = new Time(0, 65, 0);
        }
        catch (IllegalArgumentException e) {
            return true;
        }
        return false;
    }

    public static boolean invalidConstructor4() {
        try {
            Time t = new Time(0, -5, 0);
        }
        catch (IllegalArgumentException e) {
            return true;
        }
        return false;
    }

    public static boolean invalidConstructor5() {
        try {
            Time t = new Time(0, 0, 199);
        }
        catch (IllegalArgumentException e) {
            return true;
        }
        return false;
    }

    public static boolean invalidConstructor6() {
        try {
            Time t = new Time(0, 0, -321);
        }
        catch (IllegalArgumentException e) {
            return true;
        }
        return false;
    }

    public static boolean validFromSeconds1() {
        Time t = Time.fromSeconds(0);
        return t.hour == 0 && t.minute == 0 && t.second == 0;
    }

    public static boolean validFromSeconds2() {
        Time t = Time.fromSeconds(54299);
        return t.hour == 15 && t.minute == 4 && t.second == 59;
    }

    public static boolean invalidFromSeconds1() {
        try {
            Time t = Time.fromSeconds(-1);
        }
        catch (IllegalArgumentException e) {
            return true;
        }
        return false;
    }

    public static boolean invalidFromSeconds2() {
        try {
            Time t = Time.fromSeconds(86400);
        }
        catch (IllegalArgumentException e) {
            return true;
        }
        return false;
    }

    public static boolean toString1() {
        Time t = new Time(12, 12, 12);
        return t.toString().equals("12:12:12");
    }

    public static boolean toString2() {
        Time t = new Time(1, 2, 3);
        return t.toString().equals("01:02:03");
    }

    public static boolean toSeconds1() {
        Time t = new Time(14, 41, 1);
        return t.toSeconds() == 52861;
    }

    public static boolean toSeconds2() {
        Time t = new Time(0, 2, 3);
        return t.toSeconds() == 123;
    }
}

class Main {
    public static void main(String[] args) {
        LinkedHashMap<String, Supplier<Boolean>> tests = new LinkedHashMap<>();
        tests.put("validConstructor1", Test::validConstructor1);
        tests.put("validConstructor2", Test::validConstructor2);
        tests.put("invalidConstructor1", Test::invalidConstructor1);
        tests.put("invalidConstructor2", Test::invalidConstructor2);
        tests.put("invalidConstructor3", Test::invalidConstructor3);
        tests.put("invalidConstructor4", Test::invalidConstructor4);
        tests.put("invalidConstructor5", Test::invalidConstructor5);
        tests.put("invalidConstructor6", Test::invalidConstructor6);
        tests.put("validFromSeconds1", Test::validFromSeconds1);
        tests.put("validFromSeconds2", Test::validFromSeconds2);
        tests.put("invalidFromSeconds1", Test::invalidFromSeconds1);
        tests.put("invalidFromSeconds2", Test::invalidFromSeconds2);
        tests.put("toString1", Test::toString1);
        tests.put("toString2", Test::toString2);
        tests.put("toSeconds1", Test::toSeconds1);
        tests.put("toSeconds2", Test::toSeconds2);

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
