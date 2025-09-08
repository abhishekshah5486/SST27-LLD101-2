public class HazelnutDecorator extends Beverage {
    private Beverage beverage;

    public HazelnutDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 25;
    }
}
