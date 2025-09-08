public class IceDecorator extends Beverage {
    private Beverage beverage;

    public IceDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 0;
    }
}


