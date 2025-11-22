package tasks.streamApi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
//Дан список строк. Необходимо сгруппировать их по длине и результат представить в виде Map<Integer, List<String>>,
// где ключ — длина строки, значение — список строк этой длины.
//
//Вход: List<String> words = Arrays.asList("one", "two", "three", "four", "five");
//
//Ожидаемый вывод (порядок может отличаться): {3=[one, two], 4=[four, five], 5=[three]}
public class LengthOfStrings {
    public static void main(String[] args) {

        List<String> words = Arrays.asList("one", "two", "three", "four", "five");
        Map<Integer, List<String>> groups = words.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(groups);
    }
}
