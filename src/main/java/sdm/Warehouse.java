package sdm;

import sdm.order.Product;

public interface Warehouse {
    boolean hasInventory(Product product);
}
