package tasks.streamApi;


//Дан список целых чисел. Необходимо найти все элементы,
// которые встречаются более одного раза, и вернуть их в виде списка.

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DuplicatesSearch {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 2, 5, 3, 6);
        List<Integer> result = numbers.stream()
                .collect(Collectors.groupingBy(e->e, Collectors.counting()))
                .entrySet().stream()
                .filter(entry->entry.getValue()>1)
                .map(Map.Entry::getKey)
                .toList();






    }
}
