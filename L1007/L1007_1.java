import java.util.*;

public class L1007_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // 總座位數 (偶數)
        int M = sc.nextInt(); // 已佔座位數
        if (N < 2 || N > 30 || N % 2 != 0) {
            System.out.println("N must be even and 2..30");
            return;
        }

        boolean[] taken = new boolean[N + 1]; // 座位從 1 開始
        for (int i = 0; i < M; i++) {
            int s = sc.nextInt();
            if (s >= 1 && s <= N) taken[s] = true;
        }

        int rows = N / 2; // 每列 2 個座位，總列數 = N/2
        int count = 0;
        List<String> pairs = new ArrayList<>();

        // 同列左右相鄰：每列 (2*r+1, 2*r+2)
        for (int r = 0; r < rows; r++) {
            int a = 2 * r + 1;
            int b = a + 1;
            if (!taken[a] && !taken[b]) {
                count++;
                pairs.add("(" + a + "," + b + ")");
            }
        }

        // 上下相鄰：同欄相鄰 (座號差為 2)，每列與下一列比對
        for (int r = 0; r < rows - 1; r++) {
            // 左欄: seat = 2*r+1  與 seat+2
            int a1 = 2 * r + 1;
            int b1 = a1 + 2;
            if (!taken[a1] && !taken[b1]) {
                count++;
                pairs.add("(" + a1 + "," + b1 + ")");
            }
            // 右欄: seat = 2*r+2  與 seat+2
            int a2 = 2 * r + 2;
            int b2 = a2 + 2;
            if (!taken[a2] && !taken[b2]) {
                count++;
                pairs.add("(" + a2 + "," + b2 + ")");
            }
        }

        // 輸出座位圖（每列兩個，從上到下）
        System.out.println("=== 座位圖 (O=空位, X=被佔) ===");
        for (int r = 0; r < rows; r++) {
            int a = 2 * r + 1;
            int b = a + 1;
            System.out.printf("%2d:%s  %2d:%s%n",
                    a, taken[a] ? "X" : "O",
                    b, taken[b] ? "X" : "O");
        }

        // 輸出結果
        System.out.println("\n可相鄰組合數: " + count);
        System.out.println("組合清單: " + pairs);
    }
}