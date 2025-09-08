public class CoconutMilkDecorator extends Beverage {
    private Beverage beverage;

    public CoconutMilkDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 15;
    }
}


