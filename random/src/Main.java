import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Random taixiu = new Random();
        int number1, number2, number3;
        number1 = taixiu.nextInt(1, 6);
        number2 = taixiu.nextInt(1, 6);
        number3 = taixiu.nextInt(1, 6);
        int sum = number1 + number2 + number3;
        System.out.println(number1 + " " + number2 + " " + number3);
        if (sum <= 10) {
            System.out.println("Xỉu");
        } else
        {
            System.out.println("Tài");
        }
    }
}