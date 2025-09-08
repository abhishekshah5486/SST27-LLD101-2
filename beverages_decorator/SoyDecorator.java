public class SoyDecorator extends Beverage {
    private Beverage beverage;

    public SoyDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 15;
    }
}


