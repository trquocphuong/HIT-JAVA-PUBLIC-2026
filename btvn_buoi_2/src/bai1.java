import java.util.Scanner;

public class bai1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner ( System.in);
        System.out.print("Nhap vao toa do diem A(x1,y1) : " );
        int x1=Integer.parseInt(sc.nextLine());
        int y1=Integer.parseInt(sc.nextLine());
        System.out.print("Nhap vao toa do diem B(x2,y2) : ");
        int x2=Integer.parseInt(sc.nextLine());
        int y2=Integer.parseInt(sc.nextLine());
        double dist= Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));
        System.out.printf("Khoang cach giua 2 diem A va B la : %.2f " , dist);
        }
    }
