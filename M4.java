import java.util.Scanner;
public class M4 {
    public static void main(String[] args){
        int k=2;
        long a=1;
        long b=1;
        long c;
        System.out.print(a+""+b+"");
                 while(k<50){
                    c=a+b;
                    System.out.println(c+"");
                    a=b;
                    b=c;
                    k++;
                }

    }

}

