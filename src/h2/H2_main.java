package h2;

public class H2_main {
    public static void main(String[] args) {

        int input = 10;

        boolean x, y, a, b, c;

        // x zuweisen
        switch (input) {
            case 10:
            case 11:
                x = true;
                break;
            default:
                x = false;
        }

        // y zuweisen
        switch (input) {
            case 1:
            case 11:
                y = true;
                break;
            default:
                y = false;
        }

        // Eigenschaften
        boolean E1 = x;
        boolean E2 = y;
        boolean E3 = (x != y);

        // a: E1 und E2
        a = (E1 && E2);

        // b: mindestens eine von E1 oder E3
        b = (E1 || E3);

        // c nach Wahrheitstabelle
        if (x && y) {
            c = false;
        } else if (x && !y) {
            c = true;
        } else if (!x && y) {
            c = false;
        } else {
            c = true;
        }

        System.out.println("input = " + input);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
    }
}

