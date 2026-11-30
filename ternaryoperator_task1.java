import java.util.Scanner;

public class ternaryoperator_task1 {
    public static void main(String[] args) {
    Scanner scr=new Scanner(System.in);
    System.out.println("enter the num");
    int num=scr.nextInt();
    System.out.println("num="+num);
    String output=(num%2==0) ? "even":"odd";
    System.out.println("output="+output);
    }
    

    
}
