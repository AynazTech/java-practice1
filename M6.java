import java.awt.*;
import java.util.Scanner;
public class M6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter a number:");
        int n = input.nextInt();
        int p = 2;
        while (n > 1) {
            int k = 0;
            while (n % p == 0) {
                n = n / p;
                k++;
            }
                if (k > 0){
                    System.out.print(p + "^" + k + "*");
            }
                p++;
        }
    }
}
