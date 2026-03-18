package factory;

import entity.*;
import java.util.Scanner;

public class ProductFactory {

    public static Product createProduct(int type, Scanner sc) {
        System.out.print("Nhap ID: ");
        String id = sc.nextLine();

        System.out.print("Nhap Ten: ");
        String name = sc.nextLine();

        System.out.print("Nhap Gia: ");
        double price = Double.parseDouble(sc.nextLine());

        if (type == 1) {
            System.out.print("Nhap Weight: ");
            double weight = Double.parseDouble(sc.nextLine());
            return new PhysicalProduct(id, name, price, weight);
        } else if (type == 2) {
            System.out.print("Nhap Size (MB): ");
            double size = Double.parseDouble(sc.nextLine());
            return new DigitalProduct(id, name, price, size);
        }

        return null;
    }
}