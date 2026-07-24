import java.util.Scanner;

public class bai3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Nhap vao so a : ");
        int a= Integer.parseInt(sc.nextLine());
        System.out.print("Nhap vao so b : ");
        int b= Integer.parseInt(sc.nextLine());
        System.out.print("Nhap vao so c : ");
        int c= Integer.parseInt(sc.nextLine());
        System.out.println("Hãy kiểm tra phép tính sau ");
        System.out.println(a + "+" + b + "=" + c);
        System.out.print("Nhập câu trả lời của bạn ");
        String answer = sc.nextLine();
        if(answer.toLowerCase().contains("đúng")||answer.toLowerCase().contains("dung"))
        {
            if(a+b==c)
            {
                System.out.println("Bạn đã trả lời đúng");
            }
            else
            {
                System.out.println("Bạn đã trả lời sai");
            }

        }
        else
        {
            if(a+b==c)
            {
                System.out.println("Bạn đã trả lời sai ");
            }
            else
            {
                System.out.println("Bạn đã trả lời đúng ");
            }
        }

    }
}
