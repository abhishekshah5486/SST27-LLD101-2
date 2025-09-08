public class CinnamonDecorator extends Beverage {
    private Beverage beverage;

    public CinnamonDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 5;
    }
    
}
