public class PumpkinSpiceDecorator extends Beverage {
    private Beverage beverage;

    public PumpkinSpiceDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 15;
    }
}


