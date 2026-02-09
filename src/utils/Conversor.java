package utils;

public class Conversor {

    public static boolean isNumeric(String value) {
        return value != null && !value.isEmpty() && value.matches("\\d+");
    }
}
