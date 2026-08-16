import java.util.ArrayList;

public class Store {

    private ArrayList<SmartPhone> inventory;

    public Store() {
        inventory = new ArrayList<>();
    }
    public void addPhoneToStore(SmartPhone phone) {
        inventory.add(phone);
    }

    public SmartPhone search(String id) {

        for (int i = 0; i < inventory.size(); i++) {

            if (inventory.get(i).getId().equals(id)) {

                return inventory.get(i);
            }
        }

        return null;
    }

    public ArrayList<SmartPhone> search(double minPrice, double maxPrice) {

        ArrayList<SmartPhone> result = new ArrayList<>();

        for (int i = 0; i < inventory.size(); i++) {

            SmartPhone phone = inventory.get(i);

            if (phone.getPrice() >= minPrice
                    && phone.getPrice() <= maxPrice) {

                result.add(phone);
            }
        }

        return result;
    }

    public ArrayList<SmartPhone> search(String keyword, boolean isName) {

        ArrayList<SmartPhone> result = new ArrayList<>();

        for (int i = 0; i < inventory.size(); i++) {

            SmartPhone phone = inventory.get(i);

            if (isName
                    && phone.getName().toLowerCase()
                    .contains(keyword.toLowerCase())) {

                result.add(phone);
            }
        }

        return result;
    }
    public void sellPhone(Customer customer, String phoneId) {

        SmartPhone phone = search(phoneId);

        if (phone == null) {

            System.out.println("Không tìm thấy điện thoại!");

            return;
        }

        if (phone.getStock() <= 0) {

            System.out.println("Điện thoại đã hết hàng!");

            return;
        }
        phone.setStock(phone.getStock() - 1);
        customer.addPhone(phone);

        System.out.println("Bán hàng thành công!");
    }

    public double calculateInventoryValue() {

        double total = 0;

        for (int i = 0; i < inventory.size(); i++) {

            SmartPhone phone = inventory.get(i);

            total += phone.getFinalPrice() * phone.getStock();
        }

        return total;
    }
}