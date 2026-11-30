class Employee{
    int id;
    String name;
    double salary;
    Employee(int id, String name, double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    void calculateSalary(){
        System.out.println("salary="+salary);
    }
}
class Developer extends  Employee{
    double bonus;
    Developer(int id, String name, double salary) {
        super(id, name, salary);
    }
      void calculateSalary(){
        bonus=salary*0.10;
        System.out.println("salary="+(salary+bonus));
    }
    
}
public class e_task2 {
    public static void main(String[] args) {
        
        Developer d=new Developer(101,"pranay",200000);
        d.calculateSalary();
        
    }
    
}
