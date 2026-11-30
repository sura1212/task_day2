 class Employee1 {
     private   int id;
     private String name;
      private  double marks;
    Employee1(int id,String name, double marks){
        this.id=id;
        this.name=name;
        this.marks=marks;

    }
    public  void  getId(){
        System.out.println(id);

    }
    public  void getName(){
        System.out.println(name);
       
    }
    public  void getMarks(){
        System.out.println(marks);
        
    }
    
}
public class  Employee{
    public static void main(String[] args) {
        Employee1 e=new Employee1(101, "pranay", 90);
        e.getId();
        e.getMarks();
        e.getName();
    }
    

}


