import java.sql.*;
import java.util.Scanner;

public class college_db {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/college_db";
        String uresname="root";
        String password="admin@123456";
        try {
            Connection con=DriverManager.getConnection(url, uresname, password);
            System.out.println("i be connection");
            Scanner sc=new Scanner(System.in);
            do {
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
                        System.out.println("enter age");
                        int age=sc.nextInt();
                        System.out.println("enter the dep");
                        String dep=sc.next();
                        System.out.println(" enter the marks");
                        double marks=sc.nextDouble();
                        String quer="insert into students values(?,?,?,?,?)";
                        PreparedStatement pre = con.prepareStatement(quer);
                        pre.setInt(1, id);
                        pre.setString(2, name);
                        pre.setInt(3,age);
                        pre.setString(4, dep);
                        pre.setDouble(5, marks);
                        pre.executeUpdate();
                        break;
                    case 2:
                        String que2="select * from students";
                       PreparedStatement pre2 = con.prepareStatement(que2);
                        ResultSet rs = pre2.executeQuery();
                         while (rs.next()) {
                             id = rs.getInt("id");
                             name = rs.getString("name");
                            age=rs.getInt("age");
                             dep=rs.getString("dep");
                             marks=rs.getDouble("marks");
                            System.out.println(id + name + age+ dep+ marks);
                            
                        }
                        break;
                    case 3:
                        System.out.println("enter the id");
                        id =sc.nextInt();
                        System.out.println("enter the new marks");
                        double newMarks=sc.nextDouble();
                        String que3="update students set marks=?  where id=?";
                        PreparedStatement pre3=con.prepareStatement(que3);
                        ResultSet r=pre3.executeQuery();
                        while(r.next()){
                            double mark=r.getDouble("marks");
                            System.out.println(mark);
                        }
                        break;
                    case 4:
                        System.out.println("enter the id");
                        id=sc.nextInt();
                        String que4="delete from students where id=?";

                        break;
                    case 5:
                         System.out.println("Program Exited");
                        System.exit(0);
                    
                    default:
                        System.out.println("Invalid Option");
                    
                
                }
                
            } while (true);

            
                
            

        } catch (Exception e) {
            System.out.println("error!!!!"+e);
        }
        
        
    }
    
}
