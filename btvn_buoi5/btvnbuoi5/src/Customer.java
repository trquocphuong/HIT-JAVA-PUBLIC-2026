import java.util.ArrayList;

public class Customer {
    private String customerName;
    private ArrayList<SmartPhone> cart;
    public Customer(String customerName)
    {
        this.customerName=customerName;
        this.cart=new ArrayList<>();
    }
    public String getCustomerName()
    {
        return customerName;
    }
    public void addPhone(SmartPhone phone)
    {
        cart.add(phone);
    }
    public void removePhone(String id)
    {
        for(int i=0;i<cart.size();i++)
        {
            if(cart.get(i).getId().equals(id))
            {
                cart.remove(i);
                return;
            }
        }
    }
    public void removePhone(int index) {
        if (index >= 0 && index < cart.size()) {
            cart.remove(index);
        } else {
            System.out.println("Index không hợp lệ!");
        }
    }

    public ArrayList<SmartPhone> getCart() {
        return new ArrayList<>(cart);
    }

    public double calculateTotalBill() {
        double total = 0;

        for (int i = 0; i < cart.size(); i++) {
            total += cart.get(i).getFinalPrice();
        }

        return total;
    }
}
