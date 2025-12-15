import java.util.Scanner;
public class M9 {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("enter a number");
        int n= input.nextInt();
        int s=0;
        int p=1;
        while(n>0){
            if(n%10!=0) {
                s = s + (n % 10) * p;
                p = p * 10;
            }
            n = n / 10;
            }
            System.out.print(s);
            }

        }