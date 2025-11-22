package tasks.codereviews;

public class NumberUtilsGood {
    public static int parsePositiveNumber(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("String cannot be null or empty");
        }

        // Проверка что строка состоит только из цифр (и минуса в начале)
        if (!str.matches("-?\\d+")) {
            throw new IllegalArgumentException("String must contain only digits");
        }

        try {
            int number = Integer.parseInt(str);
            if (number < 0) {
                throw new IllegalArgumentException("Number must be positive: " + number);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format: " + str, e);
        }
    }
}
