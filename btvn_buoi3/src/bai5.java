import java.util.Scanner;

public class bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap vao so luong dinh nui: ");
        int n = sc.nextInt();

        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        int count = 0;
        int index = 0;

        for (int x : array) {
            if (index != 0 && index != n - 1) {
                if (x > array[index - 1] && x > array[index + 1]) {
                    count++;
                }
            }
            index++;
        }

        System.out.println("So luong dinh nui tim thay la: " + count);
    }
}