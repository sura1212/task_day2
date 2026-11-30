import java.util.Scanner;

public class armstrong_task3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
        System.out.println("num="+num);
        int original = num;
        int sum = 0;

        while (num > 0) {
            int rem = num % 10;
            sum = sum + (rem * rem * rem);
            num = num / 10;
        }
        if(sum==original){
            System.out.println("armstrong num");
        }
        else{
            System.out.println("no arrmstrong num");
        }
    }
    
}
