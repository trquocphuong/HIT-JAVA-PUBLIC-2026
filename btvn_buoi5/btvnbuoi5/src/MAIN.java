import java.util.ArrayList;

public class MAIN {

    public static void main(String[] args) {
        SmartPhone phone1 = new SmartPhone("iPhone 15", 20000000, 10);

        SmartPhone phone2 = new SmartPhone("Samsung S24", 18000000, 5);

        SmartPhone phone3 = new SmartPhone("Xiaomi 14", 12000000, 8);

        System.out.println("ID phone1: " + phone1.getId());
        System.out.println("ID phone2: " + phone2.getId());
        System.out.println("ID phone3: " + phone3.getId());

        System.out.println(
                "Tổng số điện thoại: "
                        + SmartPhone.getTotalPhones()
        );

        Customer customer = new Customer("Nguyen Van A");

        customer.addPhone(phone1);
        customer.addPhone(phone2);

        System.out.println(
                "Số sản phẩm trong giỏ: "
                        + customer.getCart().size()
        );

        ArrayList<SmartPhone> cartCopy =
                customer.getCart();

        cartCopy.clear();

        System.out.println(
                "Sau khi clear bản sao: "
                        + customer.getCart().size()
        );

        Store store = new Store();

        SmartPhone phone4 = new SmartPhone("iPhone 15 Pro", 25000000, 4);

        SmartPhone phone5 = new SmartPhone("Samsung S24 Ultra", 30000000, 3);

        store.addPhoneToStore(phone1);
        store.addPhoneToStore(phone2);
        store.addPhoneToStore(phone3);
        store.addPhoneToStore(phone4);
        store.addPhoneToStore(phone5);

        SmartPhone result1 = store.search(phone1.getId());

        if (result1 != null) {
            System.out.println(
                    "Tìm theo ID: "
                            + result1.getName()
            );
        }

        ArrayList<SmartPhone> result2 =
                store.search(15000000, 26000000);

        System.out.println(
                "Số điện thoại trong khoảng giá: "
                        + result2.size()
        );

        ArrayList<SmartPhone> result3 =
                store.search("iPhone", true);

        System.out.println(
                "Số điện thoại có tên iPhone: "
                        + result3.size()
        );


        Customer customer2 = new Customer("Nguyen Van B");

        SmartPhone iphone = new SmartPhone("iPhone 16", 20000000, 5);

        store.addPhoneToStore(iphone);

        store.sellPhone(customer2, iphone.getId());

        System.out.println(
                "Giá trong kho: "
                        + iphone.getPrice()
        );

        System.out.println(
                "Giá trong giỏ khách: "
                        + customer2.getCart().get(0).getPrice()
        );

        iphone.setPrice(25000000);

        System.out.println(
                "Sau khi tăng giá trong kho:"
        );

        System.out.println(
                "Giá trong kho: "
                        + iphone.getPrice()
        );

        System.out.println(
                "Giá trong giỏ khách: "
                        + customer2.getCart().get(0).getPrice()
        );

        System.out.println(
                "VAT hiện tại: 10%"
        );

        System.out.println(
                "Tổng tiền khách phải trả: "
                        + customer2.calculateTotalBill()
        );

        System.out.println(
                "Giá trị kho: "
                        + store.calculateInventoryValue()
        );

        SmartPhone.setVatTax(0.08);

        System.out.println(
                "\nSau khi giảm VAT xuống 8%:"
        );

        System.out.println(
                "Tổng tiền khách phải trả: "
                        + customer2.calculateTotalBill()
        );

        System.out.println(
                "Giá trị kho: "
                        + store.calculateInventoryValue()
        );
    }
}