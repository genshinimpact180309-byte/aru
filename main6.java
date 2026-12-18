import java.util.Scanner;

public class Task6 {
    static long moves = 0;

    public static void hanoi(int n, char src, char dst, char aux) {
        if (n <= 0) {
            return;
        }
        hanoi(n - 1, src, aux, dst);
        moves++;
        System.out.println("disk " + n + ": " + src + " -> " + dst);
        hanoi(n - 1, aux, dst, src);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            moves = 0;
            hanoi(n, 'A', 'C', 'B');
            System.out.println(moves);
        }
        sc.close();
    }
}
