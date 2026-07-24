import java.util.Scanner;

public class bai1 {
    public static void main(String[] args) {
     final double pi= 3.14;
        Scanner sc= new Scanner(System.in);
        System.out.print("Nhap vao ban kinh inh tron: ");
        double radius = Double.parseDouble(sc.nextLine());
        double perimeter = 2*radius*pi;
        double area= pi*Math.pow(radius,2);
        System.out.printf("Chu vi hinh tron : %.3f " , perimeter);
        System.out.printf("Dien tich hinh tron la : %.3f" , area);
        }
    }
