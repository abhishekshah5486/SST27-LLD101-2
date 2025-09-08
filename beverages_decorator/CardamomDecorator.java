public class CardamomDecorator extends Beverage {
    private Beverage beverage;

    public CardamomDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 15;
    }
}


