import java.util.Scanner;

public class evennumbers_task2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
        for(int i=1;i<=num;i=i+2){
            System.out.println(i);
        }
    }
    
}
