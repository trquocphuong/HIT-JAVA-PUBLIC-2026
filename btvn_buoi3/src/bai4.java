import java.util.Scanner;

public class bai4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Nhap vao so A : ");
        int a= Integer.parseInt(sc.nextLine());
        System.out.print("Nhap vao so B : ");
        int b= Integer.parseInt(sc.nextLine());
        System.out.print("Nhap vao so C : ");
        int c= Integer.parseInt(sc.nextLine());
        System.out.println(((a>b&&a<c)||(a<b&&a>c))?a:((b>a&&b<c)||(b<a&&b>c))?b:c);
    }
}
