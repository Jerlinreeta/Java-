package ConditionalStatement;
class ValidateTime {
    public static void main(String[] args) {

        int hour = 13;
        int minute = 45;

        if (hour >= 0 && hour <= 23 && minute >= 0 && minute <= 59)
            System.out.println("Valid Time");
        else
            System.out.println("Invalid Time");
    }
}
