package tasks.streamApi;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//Дан список строк. Необходимо отфильтровать строки, длина которых больше 3 символов,
// преобразовать их в верхний регистр и объединить их в одну строку через запятую.
//
//Вход: List<String> input = Arrays.asList("Java", "is", "a", "powerful", "language");
//
//Ожидаемый вывод: JAVA, POWERFUL, LANGUAGE
public class StringConcat {
    public static void main(String[] args) {
        List<String> input = Arrays.asList("Java", "is", "a", "powerful", "language");

        String result = input.stream()
                .filter(s->s.length()>3)
                .map(String::toUpperCase)
                .collect(Collectors.joining(", "));

        System.out.println(result);

    }
}
