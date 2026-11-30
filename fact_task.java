import java.util.Scanner;

public class fact_task {
    public static void main(String[] args) {
        Scanner sce=new Scanner(System.in);
        System.out.println("enter the num");
        int num=sce.nextInt();
        int  factorial=1;
        while (num >0) {
            factorial=factorial*num;
            num--;
            
        }
        System.out.println(" factorial ="+ factorial );
    }
    
}
