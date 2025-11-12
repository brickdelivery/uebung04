package h1;

public class H1_main {
    public static void main(String[] args) {
        int zone = 5;
        double preis = 1.5;

        preis = 0;
        switch (zone) {
            case 5:
                preis += 0.7;
            case 4:
            case 3:
                preis += 0.5;
            case 2:
                preis += 0.35;
            case 1:
                preis += 2;
                break;
            case 6:
                preis = 4;
        }
        //System.out.println(preis);
    }
}
