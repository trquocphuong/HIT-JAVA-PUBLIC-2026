package model;

public class ElectronicToy extends Toy{
    private int warranty;
    public ElectronicToy(String id , String name , double price , int quantity , int warranty)
    {
        super(id,name,price,quantity);
        this.warranty=warranty;
    }
    public int getWarranty()
    {
        return warranty;
    }
    public void setWarranty(int warranty)
    {
        this.warranty=warranty;
    }



    public double calcuateDiscount() {
        if(getPrice()>500)
        {
            return getPrice()*0.05;
        }
        return 0;

    }

    public void printInfo()
    {
        super.printInfo();
        System.out.println("Thời gian bảo hành: " + warranty + " tháng");
        System.out.println("Giảm giá: " + calcuateDiscount());
    }


}
