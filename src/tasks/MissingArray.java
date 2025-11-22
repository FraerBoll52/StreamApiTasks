package tasks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MissingArray {
    public static void main(String[] args) {
        List<Integer> array = new ArrayList<>();
        array.add(2);
        array.add(3);
        array.add(7);
        int n = 7;
        missinngNumbers(array ,n);
    }

    public static void missinngNumbers(List<Integer> array, int n){
        List<Integer> newArray = new ArrayList<>(n);
        for (int i = 1; i < n; i++) {
            if (!array.contains(i)){
                newArray.add(i);
            }
        }
        System.out.println(newArray);

    }
}
