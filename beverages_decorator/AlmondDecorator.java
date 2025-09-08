public class AlmondDecorator extends Beverage {
    private Beverage beverage;

    public AlmondDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 20;
    }
}


