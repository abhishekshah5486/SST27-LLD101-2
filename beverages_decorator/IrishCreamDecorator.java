public class IrishCreamDecorator extends Beverage {
    private Beverage beverage;

    public IrishCreamDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 25;
    }
}


