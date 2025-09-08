public class GingerDecorator extends Beverage {
    private Beverage beverage;

    public GingerDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 10;
    }
}


