import java.util.Scanner;

public class bai2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Nhap canh a: ");
        int a= Integer.parseInt(sc.nextLine());
        System.out.print("Nhap canh b: ");
        int b = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap canh c: ");
        int c =Integer.parseInt(sc.nextLine());
        if(a+b>c&&a+c>b&&c+b>a)
        {
            if(a==b&&a==c)
            {
                System.out.println("Tam giac tren la tam giac deu");
            }
            else if(a==b||b==c||a==c)
            {
                System.out.println("Tam giac tren la tam giac can ");
            }
            else
            {
                System.out.println("Tam giac tren la tam giac thuong");
            }
            double perimeter = (a+b+c);
            double halfPerimeter=perimeter/2.00;
           double area  = Math.sqrt(halfPerimeter*(halfPerimeter-a)*(halfPerimeter-b)*(halfPerimeter-c));
            System.out.println("Chu vi la " + perimeter);
            System.out.printf("Dien tich la: %.2f", area);


        }
        else
        {
            System.out.println("Khong phai tam giac ");
        }

    }
}
