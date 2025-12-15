import java.util.Scanner;
public class M7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int K = 0;
        for (int i = 0; i <= 100; i++) {
            System.out.println("Enter number=");
            int n = input.nextInt();
            int p = 0;
            while (n > 0) {
                int r = n % 10;
                p = p * 10 + r;
                n = n / 10;
            }
            if (p == n) {
                K++;
            }
        }
        System.out.println(K);
    }
}