package tasks.streamApi;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

//Дан список целых чисел. Найти сумму квадратов четных чисел.
public class SumOfDegreeEvenNumbers {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        Optional<Integer> result = numbers.stream()
                .filter(n->n%2==0)
                .map(n->n*n)
                .reduce(Integer::sum);

        System.out.println(result);


    }
}
