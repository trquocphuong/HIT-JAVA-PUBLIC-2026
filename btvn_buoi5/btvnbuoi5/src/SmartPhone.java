
public class SmartPhone {
    private static double vatTax = 0.10;
    private static int totalPhones=0;
    private String id;
    private String name;
    private double price;
    private int stock;
    public SmartPhone(String name , double price,int stock)
    {
        totalPhones++;
        this.id="SP"+totalPhones;
        this.name=name;
        setPrice(price);
        setStock(stock);
    }
    public String getId()
    {
        return id;
    }
    public String getName()
    {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public void setPrice(double price)
    {
        if(price<0)
        {
            System.out.println("Lỗi");
            this.price=0;
        }
        else {
            this.price=price;
        }
    }
    public void setStock(int stock)
    {
        if(stock<0)
        {
            System.out.println("Lỗi");
            this.stock=0;
        }
        else {
            this.stock=stock;
        }
    }
    public static int getTotalPhones() {
        return totalPhones;
    }
    public static void setVatTax(double tax) {
        vatTax = tax;
    }

    public double getFinalPrice() {
        return price + price * vatTax;
    }
}




