import java.util.*;

public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Lỗi: Số không hợp lệ");
            return;
        }

        if (n == 0) {
            System.out.println("0");
            return;
        }

        Stack<Integer> stack = new Stack<>();

        while (n > 0) {
            stack.push(n % 2);
            n = n / 2;
        }

        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
    }
}
