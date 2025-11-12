package p3;

public class P3_main {
    public static void main(String[] args) {
        boolean x = true, y = true;
        boolean a = !(x != y && x == y);
        boolean b = x || true;
        boolean c = x && false;
        boolean d = (x && !y) || (!x);
        System.out.println("A: " + a + " B: " + b + " C: " + c + " D: " + d);
        x = true;
        y = false;
        a = !(x != y && x == y);
        b = x || true;
        c = x && false;
        d = (x && !y) || (!x);
        System.out.println("A: " + a + " B: " + b + " C: " + c + " D: " + d);
        x = false;
        y = true;
        a = !(x != y && x == y);
        b = x || true;
        c = x && false;
        d = (x && !y) || (!x);
        System.out.println("A: " + a + " B: " + b + " C: " + c + " D: " + d);
        x = false;
        y = false;
        a = !(x != y && x == y);
        b = x || true;
        c = x && false;
        d = (x && !y) || (!x);
        System.out.println("A: " + a + " B: " + b + " C: " + c + " D: " + d);
    }
}
