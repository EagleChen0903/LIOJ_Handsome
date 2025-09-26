import java.util.*;

public class L1007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // 總座位數 (偶數)
        int M = sc.nextInt(); // 已佔座位數
        boolean[] taken = new boolean[N + 1]; // true = 已佔，座位從1開始

        for (int i = 0; i < M; i++) {
            int seat = sc.nextInt();
            taken[seat] = true;
        }

        int half = N / 2;
        int count = 0;

        // 檢查同一排左右相鄰
        for (int row = 0; row < 2; row++) {
            int start = row * half + 1;
            int end = (row + 1) * half;
            for (int i = start; i < end; i++) {
                if (!taken[i] && !taken[i + 1]) {
                    count++;
                }
            }
        }

        // 檢查上下相鄰
        for (int i = 1; i <= half; i++) {
            if (!taken[i] && !taken[i + half]) {
                count++;
            }
        }

        System.out.println(count);
    }
}