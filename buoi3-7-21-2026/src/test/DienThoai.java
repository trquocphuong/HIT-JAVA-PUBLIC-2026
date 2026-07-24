package test;

import ProductManager.Product;

public class DienThoai {

    public static void main(String[] args) {
        Product dienThoai = new Product();
        Product iPhone = new Product("San Pham 1 ","Iphone 17 promax 1TB",2000000,100);

        System.out.println(iPhone.getId()+iPhone.getName()+" "+iPhone.getPrice()+" "+iPhone.getQuantity());
        Product samSung = new Product("San pham 2 ", "SamSung a56 5G", 1000000,200);
        System.out.println(samSung.getId()+samSung.getName()+" "+samSung.getPrice()+" "+samSung.getQuantity());
        Product apple = new Product("San Pham 3 ","apple a10",3000000,300);
        System.out.println(apple.getId()+apple.getName()+" "+apple.getPrice()+" "+apple.getQuantity());

    }
}
