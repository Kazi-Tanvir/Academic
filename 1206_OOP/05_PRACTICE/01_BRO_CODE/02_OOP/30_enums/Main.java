public class Main {
    enum Day {
        SUNDAY(1), MONDAY(2), TUESDAY(3), WEDNESDAY(4),
        THURSDAY(5), FRIDAY(6), SATURDAY(7);

        private final int dayNumber;

        Day(int dayNumber) {
            this.dayNumber = dayNumber;
        }

        public int getDayNumber() {
            return dayNumber;
        }
    }

    public static void main(String[] args) {
        Day today = Day.MONDAY;
        System.out.println("Day: " + today + " (#" + today.getDayNumber() + ")");

        switch (today) {
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY ->
                System.out.println("It is a weekday.");
            case SATURDAY, SUNDAY ->
                System.out.println("It is the weekend!");
        }
    }
}
