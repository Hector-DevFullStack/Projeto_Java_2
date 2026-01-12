public class Main {
    public static void main(String[] args) {
        // Usando Singleton
        Config config = Config.getInstance();
        System.out.println("Bem-vindo ao " + config.getSystemName());

        // Usando Facade com Strategy
        ShoppingFacade shopping1 = new ShoppingFacade(new NoDiscount());
        shopping1.buyProduct("Notebook", 3000);

        ShoppingFacade shopping2 = new ShoppingFacade(new PercentageDiscount(10));
        shopping2.buyProduct("Smartphone", 2000);
    }
}

// ---------------------- Singleton ----------------------
class Config {
    private static Config instance;
    private String systemName = "Sistema de Compras";

    private Config() {}

    public static Config getInstance() {
        if (instance == null) {
            instance = new Config();
        }
        return instance;
    }

    public String getSystemName() {
        return systemName;
    }
}

// ---------------------- Strategy ----------------------
interface DiscountStrategy {
    double applyDiscount(double value);
}

class NoDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double value) {
        return value; // sem desconto
    }
}

class PercentageDiscount implements DiscountStrategy {
    private double percentage;

    public PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double value) {
        return value - (value * percentage / 100.0);
    }
}

// ---------------------- Facade ----------------------
class ShoppingFacade {
    private DiscountStrategy discountStrategy;

    public ShoppingFacade(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public void buyProduct(String product, double price) {
        double finalPrice = discountStrategy.applyDiscount(price);
        System.out.println("Comprando " + product + " por R$ " + finalPrice);
    }
}


