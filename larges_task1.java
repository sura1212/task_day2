import java.util.Scanner;

public class larges_task1 {
    public static void main(String[] args) {
        Scanner scr=new Scanner(System.in);
        System.out.println("enter the num1");
        int num1=scr.nextInt();
        System.out.println("enter the num2");
        int num2=scr.nextInt();
        System.out.println("enter the num3");
        int num3=scr.nextInt();
        if(num1>num2 && num1>num3){
            System.out.println("num1 is larges num"+num1);
        }
        else if(num2>num1 && num2>num3){
            System.out.println("num2 is larges num"+num2);
        }
        else{
            System.out.println("num3 is larges"+num3);
        }

    }
    
}
