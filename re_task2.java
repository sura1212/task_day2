import java.util.Scanner;

public class re_task2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
        System.out.println("num="+num);
        int rever=0;
        while(num>0){
            int re=num%10;
             rever=rever*10+re;
             num=num/10;
        }
        System.out.println(rever);
    }
    
}
