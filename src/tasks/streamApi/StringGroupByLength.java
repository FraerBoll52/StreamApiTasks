package tasks.streamApi;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StringGroupByLength {
    public static void main(String[] args) {
        List<String> words = List.of("cat", "elephant", "dog", "butterfly", "ox");
        Map<Integer, List<String>> result = words.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(result);


    }
}
