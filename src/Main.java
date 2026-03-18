import entity.*;
import database.*;
import factory.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();

        while (true) {
            System.out.println("\n------ QUAN LY SAN PHAM ------");
            System.out.println("1. Them moi");
            System.out.println("2. Xem danh sach");
            System.out.println("3. Cap nhat");
            System.out.println("4. Xoa");
            System.out.println("5. Thoat");
            System.out.print("Chon: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("1. Physical | 2. Digital");
                    int type = Integer.parseInt(sc.nextLine());

                    Product p = ProductFactory.createProduct(type, sc);
                    if (p != null) {
                        db.add(p);
                        System.out.println("Them thanh cong!");
                    }
                    break;

                case 2:
                    for (Product prod : db.getAll()) {
                        prod.displayInfo();
                    }
                    break;

                case 3:
                    System.out.print("Nhap ID: ");
                    String id = sc.nextLine();
                    Product prod = db.findById(id);

                    if (prod == null) {
                        System.out.println("Khong tim thay!");
                        break;
                    }

                    System.out.print("Ten moi: ");
                    String name = sc.nextLine();

                    System.out.print("Gia moi: ");
                    double price = Double.parseDouble(sc.nextLine());

                    if (prod instanceof PhysicalProduct) {
                        System.out.print("Weight moi: ");
                        double weight = Double.parseDouble(sc.nextLine());
                        ((PhysicalProduct) prod).update(name, price, weight);
                    } else if (prod instanceof DigitalProduct) {
                        System.out.print("Size moi: ");
                        double size = Double.parseDouble(sc.nextLine());
                        ((DigitalProduct) prod).update(name, price, size);
                    }

                    System.out.println("Cap nhat thanh cong!");
                    break;

                case 4:
                    System.out.print("Nhap ID can xoa: ");
                    String delId = sc.nextLine();
                    db.delete(delId);
                    System.out.println("Da xoa!");
                    break;

                case 5:
                    System.out.println("Thoat...");
                    return;

                default:
                    System.out.println("Sai lua chon!");
            }
        }
    }
}