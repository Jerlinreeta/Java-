package a;
class MaxNumber {
    public static void main(String[] args) {

        int a = 5, b = 8, c = 3, d = 10;

        int max = (a > b ? a : b);
        max = (max > c ? max : c);
        max = (max > d ? max : d);

        System.out.println("Maximum: " + max);
    }
}
