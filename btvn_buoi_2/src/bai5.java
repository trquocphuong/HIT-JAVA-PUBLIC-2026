import java.sql.SQLOutput;
import java.util.Scanner;

public class bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap thong tin nhan vien : ");
        String infor= sc.nextLine();
        String clearInfor= infor.trim();
        String[] part = clearInfor.split("-");
        if(part.length<4)
        {
            System.out.println("Dinh dang nhap vao khong hop le. ");
            return;
        }
        String code = part[0].trim();
        String name = part[1].trim();
        String age = part[2].trim();
        String department= part[3].trim();
        if(department.toLowerCase().contains("kỹ thuật")||department.toLowerCase().contains("ky thuat"))
        {
            department = "kỹ thuật";
        }
        else {
            department="Nghiệp vụ";
        }
        int birthYear = Integer.parseInt(age);
        int rawAge= 2026-birthYear;
        String[] lastName = name.split("\\s+");
        String fullName="";
        for(int i=0;i< lastName.length;i++)
        {
            fullName=fullName + upperFirst(lastName[i])+" ";
        }
        System.out.println("Mã nhân viên: " + code +
                " | Họ và tên: " + fullName +
                " | Tuổi: " + rawAge +
                " | Bộ phận: " + department);


    }

    public  static String upperFirst ( String str )
    {
        String lowerStr= str.toLowerCase();
        String upperStr= lowerStr.substring(0,1).toUpperCase()+lowerStr.substring(1);
        return upperStr;
    }


}
