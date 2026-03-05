import java.util.*;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Lỗi: Số lượng sinh viên không hợp lệ");
            return;
        }

        List<String> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine().trim();
            list.add(name);
        }

        // tìm tên dài nhất
        String longest = list.get(0);

        for (String name : list) {
            if (name.length() > longest.length()) {
                longest = name;
            }
        }

        System.out.println("Longest name: " + longest);

        // sắp xếp alphabet
        Collections.sort(list);

        System.out.print("Sorted list: ");
        for (String name : list) {
            System.out.print(name + " ");
        }

        System.out.println();

        // đếm tên bắt đầu bằng A
        int count = 0;

        for (String name : list) {
            if (name.toUpperCase().startsWith("A")) {
                count++;
            }
        }

        System.out.println("Number of names starting with A: " + count);
    }
}
