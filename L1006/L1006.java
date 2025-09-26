import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class L1006 {

    // 計算 n 的正因數（不含自己）之和
    public static int sumOfDivisors(int n) {
        int sum = 1; // 1 一定是因數
        int sqrt = (int) Math.sqrt(n);
        for (int i = 2; i <= sqrt; i++) {
            if (n % i == 0) {
                sum += i;
                int div = n / i;
                if (div != i) sum += div; // 加上對應的商
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> inputs = new ArrayList<>();

        // 先讀入所有數字，遇到 0 結束
        while (true) {
            String line = "";
            while (line.isEmpty() && sc.hasNextLine()) {
                line = sc.nextLine().trim();
            }
            if (line.isEmpty()) break;

            int M = Integer.parseInt(line);
            if (M == 0) break;

            inputs.add(M);
        }

        // 讀完後才開始輸出
        for (int M : inputs) {
            if (M < 2 || M > 100000) {
                System.out.println("QQ");
                continue;
            }

            int candidate = sumOfDivisors(M);

            if (candidate != M && candidate > 0 && sumOfDivisors(candidate) == M) {
                System.out.println(candidate);
            } else {
                System.out.println("QQ");
            }
        }

        sc.close();
    }
}