class student{
    int id;
    String name;
    
    void  display(int id , String name){
        System.out.println("id="+id + "name="+name);
    }
}
class  sch extends  student{
    double amout;
    void display(int id, String name,double amout){
          System.out.println(id);
          System.out.println(name);
          System.out.println(amout);
    }
    
    
    

}
public class ScholarshipStudent {
    public static void main(String[] args) {
        sch s=new sch();
        s.display(101, "pranay", 10000.0);
    }
    
}
