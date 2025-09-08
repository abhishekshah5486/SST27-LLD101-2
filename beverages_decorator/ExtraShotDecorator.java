public class ExtraShotDecorator extends Beverage {
    private Beverage beverage;

    public ExtraShotDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 30;
    }
}


