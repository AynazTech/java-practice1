import java.util.Scanner;
public class M5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter a number:");
        int n = input.nextInt();
        int s = 1;
        while (n > 0) {
            s = (n % 10) * s;
            n = n / 10;
        }
            System.out.print(s);

    }
}
