package ConditionalStatement;
class ValidateDate {
    public static void main(String[] args) {

        int d = 29, m = 2, y = 2020;

        if (m < 1 || m > 12 || d < 1 || d > 31)
            System.out.println("Invalid Date");
        else if (m == 2) {
            if ((y % 400 == 0) || (y % 4 == 0 && y % 100 != 0)) {
                if (d <= 29)
                    System.out.println("Valid Date");
                else
                    System.out.println("Invalid Date");
            } else {
                if (d <= 28)
                    System.out.println("Valid Date");
                else
                    System.out.println("Invalid Date");
            }
        }
        else if (m == 4 || m == 6 || m == 9 || m == 11) {
            if (d <= 30)
                System.out.println("Valid Date");
            else
                System.out.println("Invalid Date");
        }
        else
            System.out.println("Valid Date");
    }
}
