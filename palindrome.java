import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter num");
    int num=sc.nextInt();
    int revnum=num;
    int reves=0;
    while(num>0){
        int rev=num%10;
         reves=reves*10+rev;
         num=num/10;

    }
    if(revnum== reves){
        System.out.println("num is palindrom");
    }
    else{
        System.out.println("num is not palindrom");
    }
    }
    
}
