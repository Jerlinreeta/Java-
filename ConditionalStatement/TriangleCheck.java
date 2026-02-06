package ConditionalStatement;
class TriangleCheck {
    public static void main(String[] args) {

        int a = 3, b = 4, c = 5;

        if (a + b > c && a + c > b && b + c > a)
            System.out.println("Triangle is possible");
        else
            System.out.println("Not possible");
    }
}
