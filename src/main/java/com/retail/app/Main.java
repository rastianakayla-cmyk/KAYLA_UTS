
package com.retail.app;

import com.retail.app.service.StoreService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StoreService store = new StoreService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Tampilkan Produk");
            System.out.println("3. Beli Produk");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");
            int pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Nama: ");
                    String name = sc.nextLine();
                    System.out.print("Harga: ");
                    double price = sc.nextDouble();
                    System.out.print("Stok: ");
                    int stock = sc.nextInt();
                    store.addProduct(name, price, stock);
                    break;

                case 2:
                    store.showProducts();
                    break;

                case 3:
                    System.out.print("Nama produk: ");
                    String n = sc.nextLine();
                    System.out.print("Jumlah: ");
                    int qty = sc.nextInt();
                    store.buyProduct(n, qty);
                    break;

                case 4:
                    System.out.println("Keluar...");
                    return;
            }
        }
    }
}
