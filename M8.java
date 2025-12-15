import java.util.Scanner;
public class M8 {
    public static void main(String[]args){
        for(int i=1; i<=7; i++){
           for(int j=1; j<=7;j++){
               int r= i*j;
               int p=1;
               int s=0;
               while (r>0) {
                   int q = r % 8;
                   s = s + q * p;
                   p = p * 10;
                   r = r / 8;
               }
               System.out.println(s);
               }
           }
        }
    }