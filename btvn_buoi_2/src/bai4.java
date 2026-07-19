import java.util.Scanner;

public class bai4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Nhap vao so luong hoc sinh: ");
        int student = Integer.parseInt(sc.nextLine());
        double[] score =  new double[student];
        for(int i=0;i<student;i++)
        {
            System.out.print("Nhap vao diem cua hoc sinh thu " + (i+1) + ": ");
            score[i]=Double.parseDouble(sc.nextLine());
        }
        System.out.println("Diem cao nhat la: " + findMax(score));
        System.out.printf("Diem trung binh la: %.2f",calculateAverage(score));
        System.out.println();
        System.out.println("So luong diem duoi 5 la: "+ countFailedStudent(score));
    }
    public static double findMax(double[] arr)
    {
        double max=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(max<arr[i])
            {
                max=arr[i];
            }
        }
        return max;
    }
    public static double calculateAverage(double[] arr)
    {
        double calculateSum=0;
        for(int i=0;i<arr.length;i++)
        {
            calculateSum+=arr[i];
        }
        return calculateSum/arr.length;
    }
    public static double countFailedStudent(double[] arr)
    {
        double count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<5.0)
            {
                count++;
            }
        }
        return count;
    }
}
