class Time {
    public int hour;
    public int minute;
    public int second;

    public Time(int hour, int minute, int second) throws IllegalArgumentException {
        // throw an exception if an argument is invalid

        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public static Time fromSeconds(int seconds) throws IllegalArgumentException {
        // return a Time object created from the number of seconds
    }

    public String toString() {
        // return a String representation of the time
    }
}

class Main {
    public static void main(String[] args) {

    }
}
