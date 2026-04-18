package xuatsac02_quanlysanpham;

import java.util.Scanner;

public class Product {
    public int id;
    public String name;
    public double price;

    public static int AUTO_ID = 1;

    final String WAREHOUSE_CODE = "KHO-01";

    public Product()
    {
        this.id = AUTO_ID;
        AUTO_ID++;
    }

    public Product(String name, double price)
    {
        this();
        this.name = name;
        this.price = price;
    }

    public void input()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Name: ");
        this.name = sc.nextLine();
        System.out.print("Price: ");
        this.price = sc.nextDouble();
    }

    public void print()
    {
        System.out.println("ID: " + id + " Name: " + name + " Price: " + price);
    }

    public double getPrice()
    {
        return price;
    }

}
