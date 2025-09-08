public class CreamDecorator extends Beverage {
    private Beverage beverage;

    public CreamDecorator(Beverage beverage)    {
        this.beverage = beverage;
    }

    public int cost() {
        return beverage.cost() + 15;
    }
}
