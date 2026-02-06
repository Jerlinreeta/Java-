package ConditionalStatement;
class FindMaximum {
    public static void main(String[] args) {

        int a = 7, b = 15, c = 3, d = 9;
        int max;

        if (a >= b && a >= c && a >= d)
            max = a;
        else if (b >= a && b >= c && b >= d)
            max = b;
        else if (c >= a && c >= b && c >= d)
            max = c;
        else
            max = d;

        System.out.println("Maximum: " + max);
    }
}
