package tasks.streamApi;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
//Дан список строк. Необходимо определить, все ли строки в списке уникальны, используя Stream API.
//
//Вход 1: List<String> uniqueWords = Arrays.asList("apple", "banana", "cherry");
//
//Ожидаемый вывод 1: true
//
//Вход 2: List<String> duplicateWords = Arrays.asList("apple", "banana", "apple");
//
//Ожидаемый вывод 2: false
public class DistinstStringCheck {
    public static void main(String[] args) {
        List<String> uniqueWords = Arrays.asList("apple", "banana", "cherry");
        List<String> duplicateWords = Arrays.asList("apple", "banana", "apple");
        //Решение 2
        Set<String> seenElements = new HashSet<>();
        boolean hasDuplicates = duplicateWords.stream()
                .anyMatch(s->!seenElements.add(s));


    }
    //Решение 1
    public static boolean distinstStringCheck(List<String> list){
        long originSize = list.size();
        long uniqueSize = list.stream().distinct().count();

        return originSize==uniqueSize;

    }
}
