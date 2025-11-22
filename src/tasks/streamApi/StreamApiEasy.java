package tasks.streamApi;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamApiEasy {
    public static void main(String[] args) {
        List<String> words = List.of("cat", "elephant", "dog", "butterfly", "ox");
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        List<Integer> numbers2 = List.of(5, 12, 3, 25, 18, 7);
        List<String> words2 = List.of("Java", "Python", "C++", "JavaScript");
        List<String> words3 = List.of("Java", "Python", "JavaScript", "C#", "Kotlin");


        List<String> result = words.stream()
                .filter(e->e.length()>3)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(result);

        int sum = numbers.stream()
                .filter(n->n%2==0)
                .reduce(Integer::sum)
                .orElse(0);
        System.out.println(sum);

        int max = numbers2.stream()
                .max(Integer::compareTo)
                .orElse(0);
        System.out.println(max);

        String concat = words2.stream()
                .collect(Collectors.joining(", "));
        System.out.println(concat);

        long result3 = words3.stream()
                .filter(s->s.startsWith("J"))
                .count();

    }
}
