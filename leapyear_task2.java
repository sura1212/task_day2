import java.util.Scanner;

public class leapyear_task2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        if(year%400==0){
            System.out.println("the leap year"+year);
        }
        else if(year %100 ==0){
            System.out.println("the no leap year"+year);
        }
        else if(year %4==0){
            System.out.println("the leap year="+year);
        }
        else{
            System.out.println("no leap year");
        }
    }
    
}
