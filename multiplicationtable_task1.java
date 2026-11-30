import java.util.Scanner;

public class multiplicationtable_task1 {
    public static void main(String[] args) {
        Scanner scr=new Scanner(System.in);
        System.out.println("enter the num=");
        int num=scr.nextInt();
        for(int i=1;i<=10; i++){
            System.out.println(num+"*"+i+"="+num*i);
        }

    }
    
}
