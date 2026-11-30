abstract class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract void calculateDiscount();
}

class Electronics extends Product {

    Electronics(int id, String name, double price) {
        super(id, name, price);
    }

    public void calculateDiscount() {
        double discount = price * 0.10;

        System.out.println("Price = " + price);
        System.out.println("Discount = " + discount);
        System.out.println("Final Price = " + (price - discount));
    }
}

public class prod{
    public static void main(String[] args) {

        Electronics e = new Electronics(101, "Laptop", 50000);

        e.calculateDiscount();
    }
}