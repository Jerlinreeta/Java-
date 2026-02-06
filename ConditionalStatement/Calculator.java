package ConditionalStatement;
class Calculator {
    public static void main(String[] args) {

        int a = 5, b = 2;
        char op = '+';

        switch (op) {
            case '+':
                System.out.println(a + b);
                break;
            case '-':
                System.out.println(a - b);
                break;
            case '*':
                System.out.println(a * b);
                break;
            case '/':
                System.out.println(a / b);
                break;
            case '%':
                System.out.println(a % b);
                break;
            default:
                System.out.println("Invalid Operator");
        }
    }
}
