import java.util.Scanner;

public class Task3 {
    static long callsLin = 0;
    static long callsFast = 0;

    public static long powerLinear(long a, long n, long m) {
        callsLin++;
        if (m == 1) return 0;
        if (n == 0) return 1 % m;
        return ((a % m) * powerLinear(a, n - 1, m)) % m;
    }

    public static long powerFast(long a, long n, long m) {
        callsFast++;
        if (m == 1) return 0;
        if (n == 0) return 1 % m;
        long half = powerFast(a, n / 2, m);
        long res = (half * half) % m;
        if (n % 2 == 1) {
            res = (res * (a % m)) % m;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLong()) {
            long a = sc.nextLong();
            long n = sc.nextLong();
            long m = sc.nextLong();

            callsLin = 0;
            long resLin = powerLinear(a, n, m);
            System.out.println("Linear: " + resLin + " (calls: " + callsLin + ")");

            callsFast = 0;
            long resFast = powerFast(a, n, m);
            System.out.println("Fast:   " + resFast + " (calls: " + callsFast + ")");
        }
        sc.close();
    }
}
