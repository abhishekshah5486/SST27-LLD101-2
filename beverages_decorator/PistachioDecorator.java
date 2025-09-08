public class PistachioDecorator extends Beverage {
    private Beverage beverage;

    public PistachioDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 20;
    }
}


