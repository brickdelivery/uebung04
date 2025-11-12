package h2;

public class H2_main {
    public static void main(String[] args) {
        boolean a, b, c, x, y;
        a = b = c = x = y = false;
        int input = 11;

        switch (input) {
            case 1:
                y = true;
                break;
            case 10:
                x = true;
                break;
            case 11:
                x = true;
                y = true;
                break;
            default:
                x = false;
                y = false;
        }
        //System.out.println(x + " " + y);
        if (x && y) a = true;
        if (x || x != y) b = true;
        if (!y) c = true;
        //System.out.println(a + " " + b + " " + c);


    }
}
