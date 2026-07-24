import ProductManager.Product;

public class Main {
    public static void main(String[] args) {
        Product s = new Product("SV210","Phuong",210,3);
        System.out.println(s.getName());
        s.setPrice(2007);
        System.out.println(s.getPrice());
        s.setName("Thanh");
        System.out.println(s.getName());
        }
    }
