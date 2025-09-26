import java.util.ArrayList; // 動態陣列，可以存放不固定數量的資料
import java.util.Scanner;   // 用來讀取輸入 (例如鍵盤輸入)

public class L1003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> results = new ArrayList<>();

        while (true) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            if (a == 0 && b == 0) {
                break; // 結束輸入
            }

            // 儲存比較大的數字，等輸入結束後再輸出
            results.add(Math.max(a, b));
        }

        sc.close();

        // 輸出所有結果
        for (int num : results) {
            System.out.println(num);
        }
    }
}