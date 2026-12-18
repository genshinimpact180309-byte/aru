import java.util.Scanner;

public class Task4 {
    static long calls = 0;

    public static long G(int n, long p, long q) {
        calls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return G(n - 1, p, q) + G(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLong()) {
            long p = sc.nextLong();
            long q = sc.nextLong();
            int n = sc.nextInt();

            calls = 0;
            long ans = G(n, p, q);
            System.out.println(ans + " (calls: " + calls + ")");
        }
        sc.close();
    }
}
