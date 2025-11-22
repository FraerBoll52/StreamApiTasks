package tasks.streamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

//Дан список целых чисел. Необходимо вычислить сумму произведений каждой пары соседних элементов.
//
//Вход: List<Integer> numbers = Arrays.asList(2, 3, 4, 5);
//
//Объяснение: (2*3) + (3*4) + (4*5) = 6 + 12 + 20 = 38
//
//Ожидаемый вывод: 38
public class SumOfElementPairs {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(2, 3, 4, 5);
        int sum = IntStream.range(0, numbers.size() - 1)
                .map(i-> numbers.get(i)*numbers.get(i+1))
                .sum();

        System.out.println(sum);


    }
}
