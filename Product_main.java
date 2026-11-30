class Product{
    int id;
    String name;
    double price;
    Product(int id,String name, double price){
        this.id=id;
        this.name=name;
        this.price=price;

    }
    public  void  getId(){
        System.out.println(id);

    }
    public  void getName(){
        System.out.println(name);
       
    }
    public  void getPrices(){
        System.out.println(price);
        
    }
}
public class Product_main {
    public static void main(String[] args) {
        Product pc=new Product(101, "cpu", 5000);
        pc.getId();
        pc.getName();
        pc.getPrices();
        
    }
    
}
