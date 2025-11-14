package h3;

public class H3_main {
    public static void main(String[] args) {

        float celsiusFloat = 14.2f;
        float fahrenheitFloat;

        double celsiusDouble = 14.2;
        double fahrenheitDouble;

        // float-Rechnung
        fahrenheitFloat = celsiusFloat * 9f / 5f + 32f;

        // double-Rechnung
        fahrenheitDouble = celsiusDouble * 9.0 / 5.0 + 32.0;

        System.out.println("FLOAT:");
        System.out.println("Celsius: " + celsiusFloat);
        System.out.println("Fahrenheit: " + fahrenheitFloat);

        System.out.println("\nDOUBLE:");
        System.out.println("Celsius: " + celsiusDouble);
        System.out.println("Fahrenheit: " + fahrenheitDouble);
    }
}

