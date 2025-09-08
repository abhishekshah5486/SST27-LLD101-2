public class ToffeeNutDecorator extends Beverage {
    private Beverage beverage;

    public ToffeeNutDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 20;
    }
}


