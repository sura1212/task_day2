import java.util.Scanner;

public class sumofdigits {
    public static void main(String[] args) {
        Scanner scr=new Scanner(System.in);
        System.out.println("enter the  num");
        int num=scr.nextInt();
        System.out.println(" the num"+num);
        int sum = 0;

        while (num > 0) {
            int rr = num % 10;
            sum = sum + rr;
            num = num / 10;
        }

        System.out.println("Sum of digits = " + sum);
        
        
        
    }
    
}
