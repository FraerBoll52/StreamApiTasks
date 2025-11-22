package tasks.streamApi;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Дан Map<String, List<String>>, где ключ - категория, значение - список слов.
// Найти самое длинное слово в каждой категории.
public class LongestWordInArray {
    public static void main(String[] args) {
        Map<String, List<String>> categories = Map.of(
                "fruits", List.of("apple", "banana", "cherry"),
                "colors", List.of("red", "green", "blue", "yellow"),
                "animals", List.of("cat", "elephant", "butterfly")
        );

        Map<String, String> result = categories.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey, entry->entry.getValue().stream()
                                .max(Comparator.comparing(String::length))
                                .orElse("")
                ));
        System.out.println(result);

    }
}
