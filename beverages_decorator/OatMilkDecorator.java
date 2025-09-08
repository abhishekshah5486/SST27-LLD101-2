public class OatMilkDecorator extends Beverage {
    private Beverage beverage;

    public OatMilkDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 15;
    }
}


