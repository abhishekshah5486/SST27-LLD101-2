public class CaramelDecorator extends Beverage {
    private Beverage beverage;

    public CaramelDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 25;
    }
}


