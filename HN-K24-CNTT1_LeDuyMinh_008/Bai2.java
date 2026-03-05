import java.util.*;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Lỗi: Số lượng phần tử không hợp lệ");
            return;
        }

        Map<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1);
            } else {
                map.put(num, 1);
            }
        }

        int max = 0;

        for (int key : map.keySet()) {
            int value = map.get(key);
            System.out.println(key + " xuất hiện: " + value + " lần");

            if (value > max) {
                max = value;
            }
        }

        System.out.println();
        System.out.print("Số xuất hiện nhiều nhất: ");

        for (int key : map.keySet()) {
            if (map.get(key) == max) {
                System.out.print(key + " ");
            }
        }

        System.out.println("(" + max + " lần)");
    }
}
