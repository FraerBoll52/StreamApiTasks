package tasks.streamApi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
//Дан список целых чисел.
// Необходимо разделить их на две группы:
// четные и нечетные, и вернуть в виде Map<Boolean, List<Integer>>,
// где ключ true - четные числа, false - нечетные.
public class EvenAndNotEven {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> result = numbers.stream()
                .collect(Collectors.groupingBy(n->n%2==0));

        System.out.println(result);
    }
}
