package tasks.streamApi;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AverageNumber {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        Double result = numbers.stream()
                .collect(Collectors.averagingDouble(Integer::doubleValue));
        System.out.println(result);
    }
}
