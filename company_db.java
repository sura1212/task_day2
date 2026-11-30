import java.sql.*;
import java.util.Scanner;

public class company_db {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/company_db";
        String uresname="root";
        String password="admin@123456";
        Scanner sc=new Scanner(System.in);
        try {
            Connection con =DriverManager.getConnection(url, uresname, password);
            System.out.println("yes connection");
                    
        
                System.out.println("1.Insert the data");
                System.out.println("2.display the data");
                System.out.println("3.upata the data");
                System.out.println("4 delect the data");
                System.out.println("5.exit");
                System.out.println("enter the option");
                int option=sc.nextInt();
                switch (option) {
                    case 1:
                        System.out.println("enter the id");
                        int id=sc.nextInt();
                        System.out.println("enter the name");
                        String name=sc.next();
                        System.out.println("enter designation");
                        String  designation=sc.next();
                        System.out.println("enter the dep");
                        String dep=sc.next();
                        System.out.println(" enter the salary ");
                        double salary =sc.nextDouble();
                        String quer="insert into employess values(?,?,?,?,?)";
                        PreparedStatement pre = con.prepareStatement(quer);
                        pre.setInt(1, id);
                        pre.setString(2, name);
                        pre.setString(3,designation);
                        pre.setString(4, dep);
                        pre.setDouble(5, salary);
                        pre.executeUpdate();
                        break;
                    case 2:
                        String que2="select * from employess ";
                       PreparedStatement pre2 = con.prepareStatement(que2);
                        ResultSet rs = pre2.executeQuery();
                         while (rs.next()) {
                             id = rs.getInt("id");
                             name = rs.getString("name");
                            designation=rs.getString("designation");
                             dep=rs.getString("dep");
                             salary=rs.getDouble("marks");
                            System.out.println(id + name + designation+ dep+ salary);
                        
                            
                        }
                    case 3:
                         System.out.println("enter the id");
                        id =sc.nextInt();
                        System.out.println("enter the new salary");
                        double newSalary=sc.nextDouble();
                        String que3="update employess set salary=?  where id=?";
                        PreparedStatement pre3=con.prepareStatement(que3);
                        ResultSet r=pre3.executeQuery();
                        while(r.next()){
                            double salarya=r.getDouble("salary");
                            System.out.println(salarya);
                        }
                        break;
                    case 4:
                        System.out.println("enter the id");
                        id=sc.nextInt();
                        String que4="delete from  employess where id=?";

                        break;
                    case 5:
                         System.out.println("Program Exited");
                        System.exit(0);
                    
                }while (true) ;
                    
                
                    
        } catch (Exception e) {
            System.out.println("error !!!"+e);
            
        }
    }
    
}
