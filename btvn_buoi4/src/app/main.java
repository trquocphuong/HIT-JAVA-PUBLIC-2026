package app;

import model.Toy;
import model.ElectronicToy;
import model.PlushToy;

public class main {
    public static void main(String[] args) {
        Toy[] toys = new Toy[3];
        toys[0] = new Toy("T01", "Bộ xếp hình", 300, 20);
        toys[1] = new ElectronicToy("T02", "Robot thông minh", 800, 10, 12);
        toys[2] = new PlushToy("T03", "Gấu bông Teddy", 250, 15, "Bông gòn");
        for (int i = 0; i < toys.length; i++) {
            toys[i].printInfo();
            System.out.println("--------------------");
        }
    }
}