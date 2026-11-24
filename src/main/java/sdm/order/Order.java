package sdm.order;

import sdm.MailService;
import sdm.Warehouse;

public class Order {
    private final Product product;
    private MailService mailService;

    public Order(Product product, int quantity) {
        this.product = product;
    }

    public void setMailer(MailService mailService) {
        this.mailService = mailService;
    }

    public void fill(Warehouse warehouse) {
        if (!warehouse.hasInventory(product)) {
            mailService.send();
        }
    }
}
