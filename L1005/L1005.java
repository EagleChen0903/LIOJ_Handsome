import java.util.Scanner;
import java.math.BigInteger;

public class L1005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int M = sc.nextInt(); // 讀取組數

        // 用來存放每筆輸出的結果
        String[] results = new String[M];

        for (int i = 0; i < M; i++) {
            BigInteger A = sc.nextBigInteger();
            BigInteger B = sc.nextBigInteger();
            int K = sc.nextInt();

            int cmp = A.compareTo(B);
            String result;

            if (cmp == 0) {
                result = "DRAW";
            } else {
                if ((cmp > 0 && K == 1) || (cmp < 0 && K == -1)) {
                    result = "A";
                } else {
                    result = "B";
                }
            }

            results[i] = result; // 暫存結果
        }
        sc.close();

        // 輸入完成後，再一次輸出所有結果
        for (String r : results) {
            System.out.println(r);
        }
    }
}