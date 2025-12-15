import java.util.Scanner;
public class M {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter a number:");
        int n = input.nextInt();
        int c = 0;
        for (int x = 1; x <= n; x++) {
            if (n % x == 0)
                c++;
        }
        if (c == 2)
            System.out.print("yes");
        if (c != 2)
            System.out.print("no");
    }}

