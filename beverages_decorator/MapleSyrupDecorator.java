public class MapleSyrupDecorator extends Beverage {
    private Beverage beverage;

    public MapleSyrupDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 25;
    }
}


