import java.util.Scanner;

public class Task7 {
    static long calls = 0;

    public static void permute(String s, String prefix) {
        calls++;
        if (s.isEmpty()) {
            System.out.print(prefix + " ");
            return;
        }
        branch(s, prefix, 0);
    }

    private static void branch(String s, String prefix, int i) {
        if (i >= s.length()) {
            return;
        }
        String rem = s.substring(0, i) + s.substring(i + 1);
        permute(rem, prefix + s.charAt(i));
        branch(s, prefix, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNext()) {
            String s = sc.next();
            calls = 0;
            permute(s, "");
            System.out.println("\n(calls: " + calls + ")");
        }
        sc.close();
    }
}
