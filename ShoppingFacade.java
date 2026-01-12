public class ShoppingFacade {
    private DiscountStrategy discountStrategy;

    public ShoppingFacade(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public void buyProduct(String product, double price) {
        double finalPrice = discountStrategy.applyDiscount(price);
        System.out.println("Comprando " + product + " por R$ " + finalPrice);
    }
}

