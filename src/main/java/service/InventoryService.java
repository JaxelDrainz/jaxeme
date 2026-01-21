package service;

import model.Product;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class InventoryService {

    private static final InventoryService INSTANCE = new InventoryService();
    public static InventoryService get() { return INSTANCE; }

    private final ObservableList<Product> products = FXCollections.observableArrayList();
    private int nextAvailableId() {
        int id = 1;
        while (true) {
            final int check = id;
            boolean used = products.stream().anyMatch(p -> p.getId() == check);
            if (!used) return id;
            id++;
        }
    }


    private InventoryService() {
        products.add(new Product(nextAvailableId(), "Rice", "Food", 6, 75000));
        products.add(new Product(nextAvailableId(), "Cement", "Building", 40, 9000));
    }

    public ObservableList<Product> getProducts() {
        return products;
    }

    public void add(String n, String c, int q, double p) {
        products.add(new Product(nextAvailableId(), n, c, q, p));
    }

    public void delete(Product p) {
        products.remove(p);
    }

    }

