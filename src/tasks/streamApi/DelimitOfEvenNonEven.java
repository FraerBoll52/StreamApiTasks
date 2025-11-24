package tasks.streamApi;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DelimitOfEvenNonEven {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        Map<Object, List<Integer>> result = numbers.stream()
                .collect(Collectors.groupingBy(i->i%2==0));
        System.out.println(result);
    }
}
