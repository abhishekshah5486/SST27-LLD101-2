public class VanillaDecorator extends Beverage {
    private Beverage beverage;

    public VanillaDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 20;
    }
}
