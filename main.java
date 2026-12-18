import java.util.Scanner;

public class Task1 {
    static long calls = 0;

    public static long sumDigits(long n, long b) {
        calls++;
        if (b < 2) {
            throw new IllegalArgumentException("Base must be >= 2");
        }
        n = Math.abs(n);
        if (n < b) {
            return n;
        }
        return (n % b) + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLong()) {
            long n = sc.nextLong();
            long b = sc.nextLong();
            calls = 0;
            long ans = sumDigits(n, b);
            System.out.println(ans + " (calls: " + calls + ")");
        }
        sc.close();
    }
}
