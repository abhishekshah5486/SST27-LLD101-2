public class AlmondMilkDecorator extends Beverage {
    private Beverage beverage;

    public AlmondMilkDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 15;
    }
}


