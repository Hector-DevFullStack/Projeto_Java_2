public class NoDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double value) {
        return value; // sem desconto
    }
}


