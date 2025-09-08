public class HoneyDecorator extends Beverage {
    private Beverage beverage;

    public HoneyDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 30;
    }
}


