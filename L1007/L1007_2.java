import java.util.*;

public class L1007_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // 總座位數 (偶數)
        int M = sc.nextInt(); // 已佔座位數
        boolean[] taken = new boolean[N + 1]; // 座位從 1 開始

        for (int i = 0; i < M; i++) {
            int s = sc.nextInt();
            if (s >= 1 && s <= N) taken[s] = true;
        }

        int rows = N / 2;
        int count = 0;

        // 同列左右相鄰
        for (int r = 0; r < rows; r++) {
            int a = 2 * r + 1;
            int b = a + 1;
            if (!taken[a] && !taken[b]) count++;
        }

        // 上下相鄰
        for (int r = 0; r < rows - 1; r++) {
            int a1 = 2 * r + 1;
            int b1 = a1 + 2;
            if (!taken[a1] && !taken[b1]) count++;

            int a2 = 2 * r + 2;
            int b2 = a2 + 2;
            if (!taken[a2] && !taken[b2]) count++;
        }

        System.out.println(count);
    }
}
