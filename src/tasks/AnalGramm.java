package tasks;

import java.util.HashMap;
import java.util.Map;

public class AnalGramm {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "world";

        boolean result = isAnnaGramm(str1, str2);
        System.out.println(result);

    }

    public static boolean isAnnaGramm(String first, String second){
        boolean result = false;
        Map<Character, Integer> firstWord = new HashMap<>();
        Map<Character, Integer> secondWord = new HashMap<>();
        for(char c: first.toCharArray()){
            firstWord.put(c, firstWord.getOrDefault(c, 0)+1);
        }
        for(char c: second.toCharArray()){
            secondWord.put(c, secondWord.getOrDefault(c, 0)+1);
        }
        return firstWord.equals(secondWord);

    }

    //ИЛИ РЕШЕНИЕ С ОДНОЙ MAP
    public static boolean isAnagramOneMap(String first, String second) {
        if (first.length() != second.length()) return false;

        Map<Character, Integer> countMap = new HashMap<>();

        // Увеличиваем счетчики для первой строки
        for (char c : first.toCharArray()) {
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }

        // Уменьшаем счетчики для второй строки
        for (char c : second.toCharArray()) {
            if (!countMap.containsKey(c)) return false; // символ не найден
            countMap.put(c, countMap.get(c) - 1);
            if (countMap.get(c) == 0) countMap.remove(c);
        }

        return countMap.isEmpty(); // Все счетчики должны обнулиться
    }


}
