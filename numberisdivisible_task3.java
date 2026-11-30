import java.util.Scanner;

public class numberisdivisible_task3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        System.out.println("num="+num);
        if(num%5==0 || num%11==0){
            System.out.println("number is divisible 5 and 11 ");

        }
        else{
            System.out.println("number is not divisible 5 and 11");
        }
    }
    
}
