package tasks.codereviews;

public class NumberUtilsAwful {
    public static int parsePositiveNumber(String str) {
        int number = Integer.parseInt(str);
        if (number < 0) {
            throw new RuntimeException("Number must be positive");
        }
        return number;
    }
}
