public class BrownSugarDecorator extends Beverage {
    private Beverage beverage;

    public BrownSugarDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 5;
    }
}


