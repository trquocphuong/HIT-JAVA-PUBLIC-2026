import java.util.Scanner;

public class bai2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Nhập vào xâu bạn muốn kiểm tra : ");
        String str= sc.nextLine();
        String clearStr= str.trim();
        String newStr="";
        for(int i=clearStr.length()-1;i>=0;i--)
        {
            newStr=newStr+ clearStr.charAt(i);
        }
        if(clearStr.equalsIgnoreCase(newStr)==true )
        {
            System.out.println(newStr.toUpperCase() + " Chuỗi này đối xứng");
        }
        else
        {
            System.out.println(clearStr.toLowerCase()+ " Chuỗi này không đối xứng");
        }

    }
}
