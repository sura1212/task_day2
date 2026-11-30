class students{
     private   int id;
     private String name;
      private  double marks;
    students(int id,String name, double marks){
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

public class students_task1 {
    public static void main(String[] args) {
        students s=new students(101, "pranay", 90);
        s.getId();
        s.getName();
        s.getMarks();
    }
  

    
}
