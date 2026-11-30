import java.util.Scanner;

public class switch_task3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num1");
        int num1=sc.nextInt();
        System.out.println("enter the num2");
        int num2=sc.nextInt();
        System.out.println("num1="+num2);
        System.out.println("num2="+num2);
        
        do {
            System.out.println("1.add");
            System.out.println("2.subtraction");
            System.out.println("3. multiplication");
            System.out.println("4.division");
            System.out.println("5.exit");
            System.out.println("enter the option:");
        int option=sc.nextInt();
            switch (option) {
            case 1:
                System.out.println("add="+num1+num2);
                
                break;
            case 2:
                System.out.println("sub="+(num1-num2));
                break;
            case 3:
                System.out.println("muti="+(num1*num2));
                break;
            case 4:
                System.out.println("division="+(num1/num2));
                break;
            case 5:
                System.out.println("exit");
                break;
            
        }
            
        } while (true);
        
    }
    
}
