package com.jumbotail.shipping.config;

import com.jumbotail.shipping.entity.*;
import com.jumbotail.shipping.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final SellerRepository sellerRepository;
    private final CustomerRepository customerRepository;
    private final WarehouseRepository warehouseRepository;
    private final ProductRepository productRepository;

    public DataLoader(SellerRepository sellerRepository,
                      CustomerRepository customerRepository,
                      WarehouseRepository warehouseRepository,
                      ProductRepository productRepository) {
        this.sellerRepository = sellerRepository;
        this.customerRepository = customerRepository;
        this.warehouseRepository = warehouseRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {

        // Seller
        Seller seller = new Seller();
        seller.setName("Nestle Seller");
        seller.setLatitude(12.9716);
        seller.setLongitude(77.5946);
        sellerRepository.save(seller);

        // Customer
        Customer customer = new Customer();
        customer.setName("Shree Kirana Store");
        customer.setPhone("9847000000");
        customer.setLatitude(13.0827);
        customer.setLongitude(80.2707);
        customerRepository.save(customer);

        // Warehouses
        Warehouse w1 = new Warehouse();
        w1.setName("BLR_Warehouse");
        w1.setLatitude(12.99999);
        w1.setLongitude(77.923273);
        warehouseRepository.save(w1);

        Warehouse w2 = new Warehouse();
        w2.setName("MUMB_Warehouse");
        w2.setLatitude(19.0760);
        w2.setLongitude(72.8777);
        warehouseRepository.save(w2);

        // Product
        Product product = new Product();
        product.setName("Maggie 500g");
        product.setPrice(10);
        product.setWeight(0.5);
        product.setSeller(seller);
        productRepository.save(product);

        System.out.println("Sample data loaded successfully!");
    }
}