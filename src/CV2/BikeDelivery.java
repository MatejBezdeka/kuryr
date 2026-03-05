package CV2;

public class BikeDelivery extends ShippingMethod{
    @Override
    public double CalculateCost(double weigth) {
        if (weigth > 5) {throw new RuntimeException();}
        return 80;
    }
}
