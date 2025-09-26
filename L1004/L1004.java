import java.util.Scanner;

public class L1004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 讀入字串數量
        int n = Integer.parseInt(sc.nextLine().trim());

        // 拼接所有字串
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(sc.nextLine().trim());
        }
        String S = sb.toString();

        // 讀入查詢次數
        int m = Integer.parseInt(sc.nextLine().trim());

        // 查詢指定位置字元並拼接結果
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < m; i++) {
            int index = Integer.parseInt(sc.nextLine().trim());
            result.append(S.charAt(index - 1)); // 注意：題目是從 1 開始算
        }

        // 輸出答案
        System.out.println(result.toString());
    }
}