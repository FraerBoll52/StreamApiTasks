package tasks;

public class DegreeOfTwo {
    public static void main(String[] args) {
        int n = 8;
        boolean result = isPowerOfTwo(n);
        System.out.println(result);

    }

    public static boolean isPowerOfTwo(int n){
        return (n>0) && (Integer.highestOneBit(n) == n);

    }
}
