import java.util.Scanner;

public class Task2 {
    static long calls = 0;

    public static void readArray(Scanner sc, int[] arr, int idx) {
        if (idx >= arr.length) {
            return;
        }
        arr[idx] = sc.nextInt();
        readArray(sc, arr, idx + 1);
    }

    public static int findMax(int[] arr, int n) {
        calls++;
        if (n <= 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        if (n == 1) {
            return arr[0];
        }
        int subMax = findMax(arr, n - 1);
        return Math.max(arr[n - 1], subMax);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            if (n > 0) {
                int[] arr = new int[n];
                readArray(sc, arr, 0);
                calls = 0;
                System.out.println(findMax(arr, n) + " (calls: " + calls + ")");
            } else {
                System.out.println("Array is empty");
            }
        }
        sc.close();
    }
}
