import java.util.Scanner;

public class bai3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Vui long dat mat khau cua ban : ");
        String password= sc.nextLine();
        String cleanedPassword = password.trim();
        if(cleanedPassword.length()<8)
        {
            System.out.println("Mat khau khong hop le ! Mat khau phai co toi thieu 8 ky tu.");

        }
        else
        {
            boolean hasNumber = false;
            boolean hasUpper = false;
            for(int i=0;i<cleanedPassword.length();i++)
            {
                char c=cleanedPassword.charAt(i);
                if(c>='0'&&c<='9')
                {
                    hasNumber=true;
                }
                if(c>='A'&&c<='Z')
                {
                    hasUpper=true;
                }

            }
            if(!hasNumber)
            {
                System.out.println("Mat khau khong hop le ! Mat khau phai co toi thieu 1 chu so.");
            }
            else
            {
                if(!hasUpper)
                {
                    System.out.println("Mat khau khong hop le! Mat khau phai co toi thieu 1 chu cai viet hoa ");
                }
                else
                {
                    System.out.println("Mat khau hop le .");
                }
            }
        }
    }
}
