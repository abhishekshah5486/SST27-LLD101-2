public class NutmegDecorator extends Beverage {
    private Beverage beverage;

    public NutmegDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 10;
    }
}


