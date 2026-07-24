package ProductManager;

public class Product {
    //thuoc tinh
    private String id;
    private String name;
    private double price;
    private int quantity;
    //constructor : ham khoi tao
    public Product (String id , String name , double price , int quantity)
    {
        this.id = id;
        this.name=name;
        this.price=price;
        this.quantity=quantity;

    }
    public Product()
    {

    }
    //getter , setter;
    public String getId()
    {
        return this.id;
    }
    public void setId(String id)
    {
        this.id=id;
    }
    public  String getName()
    {
        return this.name;
    }
    public void setName(String name)
    {
        this.name=name;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public int getQuantity()
    {
        return this.quantity;
    }
    public void setQuantity(int quantity)
    {
        this.quantity=quantity;
    }
}
