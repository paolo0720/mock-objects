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

    /**
     * Tries to fill this order from the given warehouse.
     * <p>
     * If the warehouse has no inventory for this order's product, a notification
     * is sent through the mail service set with {@link #setMailer(MailService)}.
     *
     * @param warehouse the warehouse checked for this order's product
     * @throws NullPointerException if the product is out of stock and no mail
     *                              service has been set
     */
    public void fill(Warehouse warehouse) {
        if (!warehouse.hasInventory(product)) {
            mailService.send();
        }
    }
}
