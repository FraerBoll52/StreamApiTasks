package tasks.streamApi;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Даны два списка целых чисел. Вернуть элементы первого списка, которых нет во втором.
public class DifferenceOfTwoArrays {
    public static void main(String[] args) {
        List<Integer> list1 = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> list2 = List.of(2, 4, 6);

        List<Integer> result = list1.stream()
                        .filter(e->!list2.contains(e))
                                .collect(Collectors.toList());

        System.out.println(result);


    }
}
