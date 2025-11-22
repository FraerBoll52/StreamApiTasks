package tasks.streamApi;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Поиск первого повторяющегося символа в строке
//Дана строка. Необходимо найти первый символ, который повторяется в этой строке (встречается более одного раза).
//
//Вход: String input = "java programming";
//
//Объяснение: Первый повторяющийся символ - 'a' (на позиции 0 и 2).
//
//Ожидаемый вывод: a
public class SearchOfFirstCharFrequency {
    public static void main(String[] args) {
        String input = "java programming";
        Set<Character> seen = new HashSet<>();
        input.chars()
                .mapToObj(c->(char) c)
                .filter(c->!seen.add(c))
                .findFirst()
                .orElse(null);
        System.out.println(seen);
    }
}
