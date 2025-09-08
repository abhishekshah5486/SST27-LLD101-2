public class PeppermintDecorator extends Beverage {
    private Beverage beverage;

    public PeppermintDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 10;
    }
}


