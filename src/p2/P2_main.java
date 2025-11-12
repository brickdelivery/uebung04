package p2;

public class P2_main {
    public static void main(String[] args)
    {
        int a = 3, b = 5, c = 6;
        int intResult;
        double x = 1.5, y = 2.3;
        double doubleResult;

        intResult = c - a * 3;
        System.out.println(intResult); // -3
        intResult = c / b;
        System.out.println(intResult); // 1
        intResult = a + b / c;
        System.out.println(intResult); // 3

        doubleResult = (double) c / b;
        System.out.println(doubleResult);  // 1.0 -> 1.2
        doubleResult = c + (double) a / b;
        System.out.println(doubleResult); // 6.6 -> 6.6
        doubleResult = x + y * b;
        System.out.println(doubleResult); // 13.0
    }
}
