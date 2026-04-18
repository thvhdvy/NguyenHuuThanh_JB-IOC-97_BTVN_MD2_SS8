package gioi01_tilequydoitiente;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vnd: ");
        int tien = sc.nextInt();
        System.out.print("Ty gia hien tai: " + CurrencyConverter.rate + "\n");
        System.out.print("Doi sang USD: " + CurrencyConverter.toUSD(tien) + "\n");
        System.out.println("FormatUSD: " + CurrencyConverter.formatUSD(CurrencyConverter.toUSD(tien)));
    }
}
