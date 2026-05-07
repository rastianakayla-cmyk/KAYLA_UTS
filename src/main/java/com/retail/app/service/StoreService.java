
package com.retail.app.service;

import com.retail.app.model.Product;
import com.retail.app.repository.ProductRepository;

public class StoreService {

    private ProductRepository repo = new ProductRepository();

    public void addProduct(String name, double price, int stock) {
        repo.save(new Product(name, price, stock));
    }

    public void showProducts() {
        for (Product p : repo.findAll()) {
            System.out.println(p);
        }
    }

    public void buyProduct(String name, int qty) {
        Product p = repo.findByName(name);

        if (p == null) {
            System.out.println("Produk tidak ditemukan!");
            return;
        }

        if (p.getStock() < qty) {
            System.out.println("Stok tidak cukup!");
            return;
        }

        p.reduceStock(qty);
        System.out.println("Pembelian berhasil!");
    }
}
