package tasks.streamApi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SearchOfSecondWordFrequency {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple", "orange", "pear");
        //подсчитываем частоту слов
        Map<String, Long> result = words.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(result);

        Optional<Map.Entry<String, Long>> secondMostFrequentEntry = result.entrySet().stream()
                // Сортируем записи в порядке убывания частоты (от большего к меньшему)
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                // Пропускаем самую частую запись (первую в отсортированном списке)
                .skip(1)
                // Берем следующую запись (вторую по счету)
                .findFirst();
    }
}
